package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Gesture
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.DifficultyMode
import com.example.model.DrawingTutorial
import com.example.model.UserCanvasStroke
import com.example.ui.canvas.InteractiveDrawingCanvas

private val InkPalette = listOf(
    Color(0xFF181826),
    Color(0xFF3E38D6),
    Color(0xFFFF5A36),
    Color(0xFF0D9488),
    Color(0xFFF59E0B),
    Color(0xFF7C3AED)
)

@Composable
fun TutorialPlayerScreen(
    tutorial: DrawingTutorial,
    initialMode: DifficultyMode,
    initialStrokes: List<UserCanvasStroke>,
    isFavorite: Boolean,
    referencePhotoUri: Uri?,
    onBack: () -> Unit,
    onToggleFavorite: (DifficultyMode) -> Unit,
    onSaveDrawing: (DifficultyMode, Int, List<UserCanvasStroke>) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var currentMode by remember(tutorial.id, initialMode) { mutableStateOf(initialMode) }
    val steps = remember(tutorial, currentMode) { tutorial.stepsFor(currentMode) }
    var currentStepIndex by remember(tutorial.id, currentMode) { mutableIntStateOf(0) }
    var replayTrigger by remember { mutableIntStateOf(0) }
    var showGuideOverlay by remember { mutableStateOf(true) }
    var showAnimatedHand by remember { mutableStateOf(true) }
    var showReferencePhoto by remember(referencePhotoUri) { mutableStateOf(referencePhotoUri != null) }
    var activeColor by remember { mutableStateOf(InkPalette.first()) }
    var activeBrushWidth by remember { mutableFloatStateOf(5.5f) }
    var showCompletedDialog by remember { mutableStateOf(false) }

    val userStrokes = remember(tutorial.id) {
        mutableStateListOf<UserCanvasStroke>().apply { addAll(initialStrokes) }
    }

    val currentStep = steps.getOrNull(currentStepIndex)
    val isLastStep = currentStepIndex >= steps.lastIndex

    if (showCompletedDialog) {
        AlertDialog(
            onDismissRequest = { showCompletedDialog = false },
            title = { Text("Karya Selesai!") },
            text = {
                Text(
                    "Keren! Kamu telah menyelesaikan seluruh ${steps.size} tahap menggambar '${tutorial.title}' (${currentMode.label}). Gambar kamu sudah disimpan."
                )
            },
            confirmButton = {
                Button(onClick = {
                    showCompletedDialog = false
                    onBack()
                }) {
                    Text("Kembali ke Studio")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCompletedDialog = false }) {
                    Text("Tetap di Kanvas")
                }
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top App Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali"
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tutorial.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${tutorial.category.title} • ${currentMode.label}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (!tutorial.isCustomPremium) {
                FilterChip(
                    selected = currentMode == DifficultyMode.MENENGAH,
                    onClick = {
                        currentMode = if (currentMode == DifficultyMode.PEMULA) {
                            DifficultyMode.MENENGAH
                        } else {
                            DifficultyMode.PEMULA
                        }
                        currentStepIndex = 0
                        replayTrigger++
                    },
                    label = { Text(currentMode.shortLabel) },
                    modifier = Modifier.padding(end = 4.dp)
                )
            }
            IconButton(
                onClick = { onToggleFavorite(currentMode) },
                modifier = Modifier.testTag("player_favorite_button")
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorit",
                    tint = if (isFavorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = {
                    onSaveDrawing(currentMode, currentStepIndex + 1, userStrokes.toList())
                },
                modifier = Modifier.testTag("player_save_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.BookmarkAdd,
                    contentDescription = "Simpan gambar",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 760.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Step pills selector
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(steps) { idx, step ->
                    val isSelected = idx == currentStepIndex
                    val isDone = idx < currentStepIndex
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = when {
                            isSelected -> MaterialTheme.colorScheme.primary
                            isDone -> MaterialTheme.colorScheme.tertiaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainer
                        },
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable {
                                currentStepIndex = idx
                                replayTrigger++
                            }
                            .testTag("step_pill_${idx + 1}")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        ) {
                            if (isDone) {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                            }
                            Text(
                                text = "Tahap ${step.stepNumber}",
                                style = MaterialTheme.typography.labelMedium,
                                color = when {
                                    isSelected -> Color.White
                                    isDone -> MaterialTheme.colorScheme.onTertiaryContainer
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // Instruction Card
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${currentStepIndex + 1}",
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = currentStep?.title ?: "",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = currentStep?.instruction ?: "",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            // Interactive Canvas + Overlay Quick Controls
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
            ) {
                InteractiveDrawingCanvas(
                    steps = steps,
                    currentStepIndex = currentStepIndex,
                    replayTrigger = replayTrigger,
                    showGuideOverlay = showGuideOverlay,
                    showAnimatedHand = showAnimatedHand,
                    referencePhotoUri = referencePhotoUri,
                    showReferencePhoto = showReferencePhoto,
                    userStrokes = userStrokes,
                    activeColor = activeColor,
                    activeBrushWidth = activeBrushWidth,
                    onStrokeAdded = { stroke -> userStrokes.add(stroke) },
                    modifier = Modifier.fillMaxSize()
                )

                // Top-right mini tool pills on canvas
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                ) {
                    CanvasQuickButton(
                        icon = Icons.Filled.PlayArrow,
                        contentDescription = "Putar ulang animasi tangan",
                        active = true,
                        onClick = { replayTrigger++ }
                    )
                    CanvasQuickButton(
                        icon = Icons.Filled.Gesture,
                        contentDescription = "Tampilkan atau sembunyikan animasi tangan",
                        active = showAnimatedHand,
                        onClick = { showAnimatedHand = !showAnimatedHand }
                    )
                    CanvasQuickButton(
                        icon = if (showGuideOverlay) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                        contentDescription = "Tampilkan atau sembunyikan garis bantu",
                        active = showGuideOverlay,
                        onClick = { showGuideOverlay = !showGuideOverlay }
                    )
                    if (referencePhotoUri != null) {
                        CanvasQuickButton(
                            icon = Icons.Filled.Photo,
                            contentDescription = "Foto referensi",
                            active = showReferencePhoto,
                            onClick = { showReferencePhoto = !showReferencePhoto }
                        )
                    }
                }

                // Bottom-left Undo & Clear pills
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp)
                ) {
                    CanvasQuickButton(
                        icon = Icons.AutoMirrored.Filled.Undo,
                        contentDescription = "Urungkan goresan",
                        active = userStrokes.isNotEmpty(),
                        onClick = {
                            if (userStrokes.isNotEmpty()) {
                                userStrokes.removeAt(userStrokes.lastIndex)
                            }
                        }
                    )
                    CanvasQuickButton(
                        icon = Icons.Filled.DeleteSweep,
                        contentDescription = "Bersihkan kanvas",
                        active = userStrokes.isNotEmpty(),
                        onClick = { userStrokes.clear() }
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // Color & Brush Size Bar
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        InkPalette.forEach { color ->
                            val selected = activeColor == color
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(color)
                                    .then(
                                        if (selected) {
                                            Modifier.border(2.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
                                        } else Modifier
                                    )
                                    .clickable { activeColor = color }
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        listOf(3.5f to 10.dp, 5.5f to 14.dp, 9f to 18.dp).forEach { (width, dotSize) ->
                            val selected = activeBrushWidth == width
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (selected) MaterialTheme.colorScheme.primaryContainer
                                        else Color.Transparent
                                    )
                                    .clickable { activeBrushWidth = width },
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(dotSize)
                                        .clip(CircleShape)
                                        .background(activeColor)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
        }

        // Bottom Navigation: Back & Tombol Lanjut
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 760.dp)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (currentStepIndex > 0) {
                    OutlinedButton(
                        onClick = {
                            currentStepIndex--
                            replayTrigger++
                        },
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .height(50.dp)
                            .testTag("prev_step_button")
                    ) {
                        Text("Sebelumnya")
                    }
                }

                Button(
                    onClick = {
                        if (!isLastStep) {
                            currentStepIndex++
                            replayTrigger++
                        } else {
                            onSaveDrawing(currentMode, steps.size, userStrokes.toList())
                            showCompletedDialog = true
                        }
                    },
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isLastStep) {
                            MaterialTheme.colorScheme.tertiary
                        } else {
                            MaterialTheme.colorScheme.secondary
                        }
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("next_step_button")
                ) {
                    Text(
                        text = if (isLastStep) "Selesai & Simpan" else "Lanjut ke Tahap ${currentStepIndex + 2}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = if (isLastStep) Icons.Filled.Check else Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CanvasQuickButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    active: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = CircleShape,
        color = if (active) Color.White.copy(alpha = 0.94f) else Color.White.copy(alpha = 0.72f),
        shadowElevation = 2.dp,
        modifier = Modifier
            .size(38.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
