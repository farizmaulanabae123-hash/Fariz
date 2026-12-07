package com.example.viewmodel

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.DrawingRepository
import com.example.data.PremiumAiGenerator
import com.example.data.TutorialCatalog
import com.example.model.CustomTutorialDoc
import com.example.model.DifficultyMode
import com.example.model.DrawingCategory
import com.example.model.DrawingTutorial
import com.example.model.FavoriteDoc
import com.example.model.SavedDrawingDoc
import com.example.model.UserCanvasStroke
import com.example.model.UserProfileDoc
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DataUiState<out T> {
    data object Loading : DataUiState<Nothing>
    data class Success<T>(val data: T) : DataUiState<T>
    data class Error(val message: String) : DataUiState<Nothing>
}

sealed interface AiGenerationState {
    data object Idle : AiGenerationState
    data class Processing(val mode: DifficultyMode) : AiGenerationState
    data class Ready(val tutorialId: String, val title: String) : AiGenerationState
    data class Error(val message: String) : AiGenerationState
}

data class StudioDashboardData(
    val profile: UserProfileDoc?,
    val favorites: List<FavoriteDoc>,
    val customTutorials: List<CustomTutorialDoc>,
    val savedDrawings: List<SavedDrawingDoc>
)

class StudioViewModel(
    private val repository: DrawingRepository,
    private val aiGenerator: PremiumAiGenerator,
    private val currentUserId: String
) : ViewModel() {

    companion object {
        private const val TAG = "StudioViewModel"
        private const val STOP_TIMEOUT_MS = 5000L
    }

    private val _selectedCategory = MutableStateFlow<DrawingCategory?>(null)
    val selectedCategory: StateFlow<DrawingCategory?> = _selectedCategory.asStateFlow()

    private val _selectedMode = MutableStateFlow(DifficultyMode.PEMULA)
    val selectedMode: StateFlow<DifficultyMode> = _selectedMode.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _aiState = MutableStateFlow<AiGenerationState>(AiGenerationState.Idle)
    val aiState: StateFlow<AiGenerationState> = _aiState.asStateFlow()

    private val _selectedImageUri = MutableStateFlow<Uri?>(null)
    val selectedImageUri: StateFlow<Uri?> = _selectedImageUri.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    // Keep reference photos mapped by tutorialId during active session for optional trace overlay
    private val _customImageUris = MutableStateFlow<Map<String, Uri>>(emptyMap())
    val customImageUris: StateFlow<Map<String, Uri>> = _customImageUris.asStateFlow()

    val dashboardState: StateFlow<DataUiState<StudioDashboardData>> = combine(
        repository.observeProfile(currentUserId),
        repository.observeFavorites(currentUserId),
        repository.observeCustomTutorials(currentUserId),
        repository.observeSavedDrawings(currentUserId)
    ) { profile, favorites, customTutorials, savedDrawings ->
        DataUiState.Success(
            StudioDashboardData(
                profile = profile,
                favorites = favorites,
                customTutorials = customTutorials,
                savedDrawings = savedDrawings
            )
        ) as DataUiState<StudioDashboardData>
    }.catch { error ->
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val rootError = firestoreError ?: error
        Log.w(TAG, "Error observing studio dashboard", rootError)
        emit(DataUiState.Error(rootError.localizedMessage ?: "Gagal memuat data studio."))
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = DataUiState.Loading
    )

    init {
        viewModelScope.launch {
            val displayName = Firebase.auth.currentUser?.displayName ?: "Seniman Rizz"
            repository.ensureUserProfile(displayName)
        }
    }

    fun selectCategory(category: DrawingCategory?) {
        _selectedCategory.value = category
    }

    fun selectMode(mode: DifficultyMode) {
        _selectedMode.value = mode
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun activatePremium(active: Boolean = true) {
        viewModelScope.launch {
            val result = repository.setPremiumActive(active)
            _statusMessage.value = if (result.isSuccess) {
                if (active) "Drawing-Rizz Premium aktif! Unggah foto dari galeri sekarang."
                else "Status Premium diperbarui."
            } else {
                result.exceptionOrNull()?.localizedMessage ?: "Gagal memperbarui status Premium."
            }
        }
    }

    fun toggleFavorite(tutorial: DrawingTutorial, mode: DifficultyMode, currentlyFavorite: Boolean) {
        viewModelScope.launch {
            val result = repository.toggleFavorite(tutorial, mode, currentlyFavorite)
            _statusMessage.value = if (result.isSuccess) {
                if (currentlyFavorite) "${tutorial.title} dihapus dari Favorit."
                else "${tutorial.title} disimpan ke Favorit!"
            } else {
                result.exceptionOrNull()?.localizedMessage ?: "Gagal memperbarui Favorit."
            }
        }
    }

    fun saveDrawing(
        tutorial: DrawingTutorial,
        mode: DifficultyMode,
        completedSteps: Int,
        strokes: List<UserCanvasStroke>
    ) {
        viewModelScope.launch {
            val result = repository.saveDrawingProgress(tutorial, mode, completedSteps, strokes)
            _statusMessage.value = if (result.isSuccess) {
                "Karya '${tutorial.title}' berhasil disimpan!"
            } else {
                result.exceptionOrNull()?.localizedMessage ?: "Gagal menyimpan karya."
            }
        }
    }

    fun deleteSavedDrawing(drawingId: String) {
        viewModelScope.launch {
            val result = repository.deleteSavedDrawing(drawingId)
            if (result.isFailure) {
                _statusMessage.value = result.exceptionOrNull()?.localizedMessage ?: "Gagal menghapus gambar."
            }
        }
    }

    fun deleteCustomTutorial(tutorialId: String) {
        viewModelScope.launch {
            val result = repository.deleteCustomTutorial(tutorialId)
            _statusMessage.value = if (result.isSuccess) {
                "Panduan AI dihapus."
            } else {
                result.exceptionOrNull()?.localizedMessage ?: "Gagal menghapus panduan."
            }
        }
    }

    fun onPhotoPicked(uri: Uri) {
        _selectedImageUri.value = uri
        _aiState.value = AiGenerationState.Idle
    }

    fun resetAiState() {
        _aiState.value = AiGenerationState.Idle
    }

    fun generateTutorialFromPickedPhoto(context: Context, mode: DifficultyMode) {
        val uri = _selectedImageUri.value
        if (uri == null) {
            _aiState.value = AiGenerationState.Error("Pilih gambar dari galeri terlebih dahulu.")
            return
        }
        viewModelScope.launch {
            _aiState.value = AiGenerationState.Processing(mode)
            try {
                val generated = aiGenerator.generateTutorialFromImage(context, uri, mode)
                val saveResult = repository.saveCustomTutorial(
                    title = generated.title,
                    mode = mode,
                    summary = generated.summary,
                    steps = generated.steps
                )
                saveResult.fold(
                    onSuccess = { newId ->
                        _customImageUris.value = _customImageUris.value + (newId to uri)
                        _aiState.value = AiGenerationState.Ready(newId, generated.title)
                        _statusMessage.value = "Panduan '${generated.title}' siap digambar!"
                    },
                    onFailure = { err ->
                        _aiState.value = AiGenerationState.Error(
                            err.localizedMessage ?: "Panduan dibuat tetapi gagal disimpan ke cloud."
                        )
                    }
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI tutorial generation timed out", e)
                _aiState.value = AiGenerationState.Error(
                    "Pemrosesan gambar memakan waktu terlalu lama. Silakan coba lagi."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Failed to generate tutorial from photo", e)
                _aiState.value = AiGenerationState.Error(
                    e.localizedMessage ?: "Gagal memproses gambar menjadi panduan."
                )
            }
        }
    }

    fun resolveTutorial(
        tutorialId: String,
        customTutorials: List<CustomTutorialDoc>
    ): DrawingTutorial? {
        if (tutorialId.startsWith("custom_")) {
            val rawId = tutorialId.removePrefix("custom_")
            return customTutorials.firstOrNull { it.id == rawId }?.toDrawingTutorial()
        }
        return TutorialCatalog.findBuiltIn(tutorialId)
    }
}
