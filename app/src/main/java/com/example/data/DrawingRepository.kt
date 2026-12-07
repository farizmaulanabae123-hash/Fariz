package com.example.data

import android.content.Context
import com.example.R
import com.example.firebase.OperationType
import com.example.firebase.handleFirestoreError
import com.example.model.CustomTutorialDoc
import com.example.model.DifficultyMode
import com.example.model.DrawingCategory
import com.example.model.DrawingStep
import com.example.model.DrawingTutorial
import com.example.model.FavoriteDoc
import com.example.model.SavedDrawingDoc
import com.example.model.UserCanvasStroke
import com.example.model.UserProfileDoc
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID

class DrawingRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("Pengguna harus masuk dengan Google terlebih dahulu.")
    }

    private fun sanitizeId(raw: String): String {
        val cleaned = raw.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        return cleaned.take(120).ifBlank { "item_${System.currentTimeMillis()}" }
    }

    fun observeProfile(userId: String): Flow<UserProfileDoc?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObject(
                        UserProfileDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    unwrapAndLog(error, OperationType.GET, path, userId)
                    throw error
                }
        )
    }

    fun observeFavorites(userId: String): Flow<List<FavoriteDoc>> = flow {
        val path = "users/$userId/favorites"
        emitAll(
            db.collection("users").document(userId).collection("favorites")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        FavoriteDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    unwrapAndLog(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    fun observeCustomTutorials(userId: String): Flow<List<CustomTutorialDoc>> = flow {
        val path = "users/$userId/custom_tutorials"
        emitAll(
            db.collection("users").document(userId).collection("custom_tutorials")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CustomTutorialDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    unwrapAndLog(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    fun observeSavedDrawings(userId: String): Flow<List<SavedDrawingDoc>> = flow {
        val path = "users/$userId/saved_drawings"
        emitAll(
            db.collection("users").document(userId).collection("saved_drawings")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        SavedDrawingDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.updatedAt?.seconds ?: 0L }
                }
                .catch { error ->
                    unwrapAndLog(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    private fun unwrapAndLog(
        error: Throwable,
        operationType: OperationType,
        path: String,
        expectedUid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == expectedUid) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
    }

    suspend fun ensureUserProfile(displayName: String): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val safeName = displayName.trim().ifBlank { "Seniman Rizz" }.take(80)
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "premiumActive" to false,
                    "completedCount" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun setPremiumActive(active: Boolean): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snap = docRef.get().await()
            if (!snap.exists()) {
                val name = auth.currentUser?.displayName?.trim()?.ifBlank { "Seniman Rizz" }?.take(80)
                    ?: "Seniman Rizz"
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "displayName" to name,
                        "premiumActive" to active,
                        "completedCount" to 0L,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.update(
                    mapOf(
                        "premiumActive" to active,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleFavorite(
        tutorial: DrawingTutorial,
        mode: DifficultyMode,
        currentlyFavorite: Boolean
    ): Result<Unit> {
        var docPath = "users/unauthenticated/favorites"
        return try {
            val uid = requireUserId()
            val favId = sanitizeId(tutorial.id)
            val docRef = db.collection("users").document(uid)
                .collection("favorites").document(favId)
            docPath = docRef.path
            if (currentlyFavorite) {
                docRef.delete().await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "tutorialId" to sanitizeId(tutorial.id),
                    "title" to tutorial.title.trim().take(100).ifBlank { "Tutorial" },
                    "category" to tutorial.category.title.take(40),
                    "difficultyMode" to mode.name,
                    "createdAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(
                e,
                if (currentlyFavorite) OperationType.DELETE else OperationType.CREATE,
                docPath
            )
            Result.failure(e)
        }
    }

    suspend fun saveCustomTutorial(
        title: String,
        mode: DifficultyMode,
        summary: String,
        steps: List<DrawingStep>
    ): Result<String> {
        var docPath = "users/unauthenticated/custom_tutorials"
        return try {
            val uid = requireUserId()
            val customId = sanitizeId("ai_${UUID.randomUUID().toString().replace("-", "").take(12)}")
            val docRef = db.collection("users").document(uid)
                .collection("custom_tutorials").document(customId)
            docPath = docRef.path

            val safeSteps = steps.take(12).mapIndexed { index, step ->
                mapOf(
                    "stepNumber" to (index + 1),
                    "title" to step.title.trim().take(80).ifBlank { "Tahap ${index + 1}" },
                    "instruction" to step.instruction.trim().take(240).ifBlank { "Ikuti garis panduan." },
                    "strokes" to step.strokes.take(25).map { stroke ->
                        val flatPoints = mutableListOf<Double>()
                        stroke.points.take(60).forEach { pt ->
                            flatPoints.add(pt.x.toDouble())
                            flatPoints.add(pt.y.toDouble())
                        }
                        mapOf(
                            "colorHex" to stroke.colorHex,
                            "width" to stroke.strokeWidth.toDouble(),
                            "guideConstruction" to stroke.isGuideConstruction,
                            "points" to flatPoints
                        )
                    }
                )
            }

            val payload = mapOf(
                "userId" to uid,
                "title" to title.trim().take(100).ifBlank { "Panduan AI" },
                "category" to DrawingCategory.PREMIUM_AI.title,
                "difficultyMode" to mode.name,
                "summary" to summary.trim().take(300).ifBlank { "Tutorial otomatis dari gambar galeri." },
                "steps" to safeSteps,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success("custom_$customId")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomTutorial(docId: String): Result<Unit> {
        var docPath = "users/unauthenticated/custom_tutorials/$docId"
        return try {
            val uid = requireUserId()
            val cleanId = sanitizeId(docId.removePrefix("custom_"))
            val docRef = db.collection("users").document(uid)
                .collection("custom_tutorials").document(cleanId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveDrawingProgress(
        tutorial: DrawingTutorial,
        mode: DifficultyMode,
        completedSteps: Int,
        strokes: List<UserCanvasStroke>
    ): Result<Unit> {
        var docPath = "users/unauthenticated/saved_drawings"
        return try {
            val uid = requireUserId()
            val cleanTutId = sanitizeId(tutorial.id)
            val drawingId = sanitizeId("${cleanTutId}_${mode.name}")
            val docRef = db.collection("users").document(uid)
                .collection("saved_drawings").document(drawingId)
            docPath = docRef.path

            val stepsCount = tutorial.stepsFor(mode).size.coerceIn(1, 20)
            val safeCompleted = completedSteps.coerceIn(0, stepsCount)
            val serializedStrokes = strokes.takeLast(400).map { stroke ->
                val flatPoints = mutableListOf<Double>()
                stroke.points.take(120).forEach { pt ->
                    flatPoints.add(pt.x.toDouble())
                    flatPoints.add(pt.y.toDouble())
                }
                mapOf(
                    "colorArgb" to stroke.colorArgb,
                    "strokeWidth" to stroke.strokeWidth.toDouble(),
                    "points" to flatPoints
                )
            }

            val existing = docRef.get().await()
            if (existing.exists()) {
                docRef.update(
                    mapOf(
                        "tutorialTitle" to tutorial.title.trim().take(100),
                        "difficultyMode" to mode.name,
                        "completedSteps" to safeCompleted.toLong(),
                        "totalSteps" to stepsCount.toLong(),
                        "strokes" to serializedStrokes,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "tutorialId" to cleanTutId,
                        "tutorialTitle" to tutorial.title.trim().take(100),
                        "category" to tutorial.category.title.take(40),
                        "difficultyMode" to mode.name,
                        "completedSteps" to safeCompleted.toLong(),
                        "totalSteps" to stepsCount.toLong(),
                        "strokes" to serializedStrokes,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }

            if (safeCompleted >= stepsCount) {
                val userDoc = db.collection("users").document(uid)
                val userSnap = userDoc.get().await()
                if (userSnap.exists()) {
                    val safeName = (userSnap.getString("displayName") ?: "Seniman Rizz").take(80)
                    userDoc.update(
                        mapOf(
                            "displayName" to safeName,
                            "completedCount" to FieldValue.increment(1L),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteSavedDrawing(drawingId: String): Result<Unit> {
        var docPath = "users/unauthenticated/saved_drawings/$drawingId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
                .collection("saved_drawings").document(sanitizeId(drawingId))
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
