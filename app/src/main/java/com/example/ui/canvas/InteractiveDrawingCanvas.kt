package com.example.ui.canvas

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.model.DrawingStep
import com.example.model.DrawingTutorial
import com.example.model.GuideStroke
import com.example.model.PointNorm
import com.example.model.UserCanvasStroke
import kotlin.math.hypot

@Composable
fun InteractiveDrawingCanvas(
    steps: List<DrawingStep>,
    currentStepIndex: Int,
    replayTrigger: Int,
    showGuideOverlay: Boolean,
    showAnimatedHand: Boolean,
    referencePhotoUri: android.net.Uri?,
    showReferencePhoto: Boolean,
    userStrokes: List<UserCanvasStroke>,
    activeColor: Color,
    activeBrushWidth: Float,
    onStrokeAdded: (UserCanvasStroke) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeDragPoints = remember { mutableStateListOf<PointNorm>() }
    val latestColor by rememberUpdatedState(activeColor)
    val latestWidth by rememberUpdatedState(activeBrushWidth)
    val latestOnStrokeAdded by rememberUpdatedState(onStrokeAdded)

    val currentStep = steps.getOrNull(currentStepIndex)
    val previousStrokes = remember(steps, currentStepIndex) {
        steps.take(currentStepIndex).flatMap { it.strokes }
    }

    val handProgress = remember { Animatable(0f) }

    LaunchedEffect(currentStepIndex, replayTrigger, steps, showAnimatedHand) {
        if (!showAnimatedHand || currentStep == null || currentStep.strokes.isEmpty()) {
            handProgress.snapTo(1f)
            return@LaunchedEffect
        }
        handProgress.snapTo(0f)
        val durationMs = (currentStep.strokes.size * 950).coerceIn(1600, 4600)
        handProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = durationMs, easing = LinearEasing)
        )
    }

    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .background(Color(0xFFFFFCF6))
            .border(1.5.dp, MaterialTheme.colorScheme.outline, MaterialTheme.shapes.large)
    ) {
        if (referencePhotoUri != null && showReferencePhoto) {
            AsyncImage(
                model = referencePhotoUri,
                contentDescription = "Foto referensi transparan",
                contentScale = ContentScale.Fit,
                alpha = 0.24f,
                modifier = Modifier.fillMaxSize()
            )
        }

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            activeDragPoints.clear()
                            val w = size.width.toFloat().coerceAtLeast(1f)
                            val h = size.height.toFloat().coerceAtLeast(1f)
                            activeDragPoints.add(
                                PointNorm(
                                    (offset.x / w).coerceIn(0f, 1f),
                                    (offset.y / h).coerceAtLeast(0f).coerceAtMost(1f)
                                )
                            )
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            val w = size.width.toFloat().coerceAtLeast(1f)
                            val h = size.height.toFloat().coerceAtLeast(1f)
                            val nx = (change.position.x / w).coerceIn(0f, 1f)
                            val ny = (change.position.y / h).coerceIn(0f, 1f)
                            val last = activeDragPoints.lastOrNull()
                            if (last == null || hypot(nx - last.x, ny - last.y) > 0.004f) {
                                activeDragPoints.add(PointNorm(nx, ny))
                            }
                        },
                        onDragEnd = {
                            if (activeDragPoints.size >= 2) {
                                latestOnStrokeAdded(
                                    UserCanvasStroke(
                                        points = activeDragPoints.toList(),
                                        colorArgb = latestColor.value.toLong(),
                                        strokeWidth = latestWidth
                                    )
                                )
                            }
                            activeDragPoints.clear()
                        },
                        onDragCancel = {
                            activeDragPoints.clear()
                        }
                    )
                }
        ) {
            // 1. Subtle sketchbook dot-grid background
            drawSketchGrid()

            // 2. Guide strokes from previous completed stages
            if (showGuideOverlay) {
                previousStrokes.forEach { stroke ->
                    val alpha = if (stroke.isGuideConstruction) 0.16f else 0.34f
                    val baseColor = parseHexColor(stroke.colorHex).copy(alpha = alpha)
                    drawNormalizedStroke(
                        points = stroke.points,
                        color = baseColor,
                        strokeWidthDp = if (stroke.isGuideConstruction) 1.8f else 2.6f,
                        dashed = stroke.isGuideConstruction
                    )
                }
            }

            // 3. Current step strokes + animated hand trace
            if (showGuideOverlay && currentStep != null && currentStep.strokes.isNotEmpty()) {
                // Faint full preview of current step so user sees target path
                currentStep.strokes.forEach { stroke ->
                    drawNormalizedStroke(
                        points = stroke.points,
                        color = parseHexColor(stroke.colorHex).copy(alpha = 0.22f),
                        strokeWidthDp = stroke.strokeWidth,
                        dashed = true
                    )
                }

                // Progressive stroke driven by handProgress (0f..1f)
                val progress = handProgress.value.coerceIn(0f, 1f)
                val handTip = drawProgressiveStepStrokes(
                    strokes = currentStep.strokes,
                    progress = progress
                )

                if (showAnimatedHand && handTip != null && progress < 0.995f) {
                    drawAnimatedHandStylus(tip = handTip)
                } else if (showAnimatedHand && handTip != null && progress >= 0.995f) {
                    // Gently rest stylus beside final point when finished
                    drawAnimatedHandStylus(tip = handTip, isResting = true)
                }
            }

            // 4. User's own committed strokes
            userStrokes.forEach { stroke ->
                drawNormalizedStroke(
                    points = stroke.points,
                    color = Color(stroke.colorArgb.toULong()),
                    strokeWidthDp = stroke.strokeWidth,
                    dashed = false
                )
            }

            // 5. Active finger stroke being drawn right now
            if (activeDragPoints.size >= 2) {
                drawNormalizedStroke(
                    points = activeDragPoints,
                    color = latestColor,
                    strokeWidthDp = latestWidth,
                    dashed = false
                )
            }
        }
    }
}

@Composable
fun TutorialVectorPreview(
    tutorial: DrawingTutorial,
    modifier: Modifier = Modifier,
    highlightColor: Color = Color(0xFF3E38D6)
) {
    val allStrokes = remember(tutorial.id) {
        tutorial.beginnerSteps.flatMap { it.strokes }.filter { !it.isGuideConstruction }
            .ifEmpty { tutorial.beginnerSteps.flatMap { it.strokes } }
    }
    Canvas(modifier = modifier) {
        allStrokes.forEach { stroke ->
            drawNormalizedStroke(
                points = stroke.points,
                color = parseHexColor(stroke.colorHex, fallback = highlightColor),
                strokeWidthDp = (stroke.strokeWidth * 0.65f).coerceIn(1.8f, 3.8f),
                dashed = stroke.isGuideConstruction
            )
        }
    }
}

@Composable
fun UserStrokesPreview(
    strokes: List<UserCanvasStroke>,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        drawSketchGrid(stepCount = 8)
        strokes.forEach { stroke ->
            drawNormalizedStroke(
                points = stroke.points,
                color = Color(stroke.colorArgb.toULong()),
                strokeWidthDp = (stroke.strokeWidth * 0.55f).coerceIn(1.6f, 5f),
                dashed = false
            )
        }
    }
}

private fun DrawScope.drawSketchGrid(stepCount: Int = 14) {
    val gridColor = Color(0xFFE7DFD3)
    val dx = size.width / stepCount
    val dy = size.height / stepCount
    for (i in 1 until stepCount) {
        for (j in 1 until stepCount) {
            drawCircle(
                color = gridColor,
                radius = 1.4.dp.toPx(),
                center = Offset(i * dx, j * dy)
            )
        }
    }
}

private fun DrawScope.drawNormalizedStroke(
    points: List<PointNorm>,
    color: Color,
    strokeWidthDp: Float,
    dashed: Boolean
) {
    if (points.size < 2) return
    val path = Path().apply {
        val first = points.first()
        moveTo(first.x * size.width, first.y * size.height)
        for (i in 1 until points.size) {
            val prev = points[i - 1]
            val curr = points[i]
            val midX = ((prev.x + curr.x) * 0.5f) * size.width
            val midY = ((prev.y + curr.y) * 0.5f) * size.height
            quadraticTo(prev.x * size.width, prev.y * size.height, midX, midY)
        }
        val last = points.last()
        lineTo(last.x * size.width, last.y * size.height)
    }

    val effect = if (dashed) {
        PathEffect.dashPathEffect(floatArrayOf(6.dp.toPx(), 5.dp.toPx()), 0f)
    } else null

    drawPath(
        path = path,
        color = color,
        style = Stroke(
            width = strokeWidthDp.dp.toPx(),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round,
            pathEffect = effect
        )
    )
}

private fun DrawScope.drawProgressiveStepStrokes(
    strokes: List<GuideStroke>,
    progress: Float
): Offset? {
    if (strokes.isEmpty()) return null

    // Weight animation time by polyline point length
    val strokeLengths = strokes.map { stroke ->
        var len = 0f
        for (i in 1 until stroke.points.size) {
            len += hypot(
                stroke.points[i].x - stroke.points[i - 1].x,
                stroke.points[i].y - stroke.points[i - 1].y
            )
        }
        len.coerceAtLeast(0.05f)
    }
    val totalLength = strokeLengths.sum().coerceAtLeast(0.05f)
    val targetDist = progress * totalLength

    var accumulated = 0f
    var tipOffset: Offset? = null

    for (idx in strokes.indices) {
        val stroke = strokes[idx]
        val sLen = strokeLengths[idx]
        val strokeColor = parseHexColor(stroke.colorHex)

        if (targetDist >= accumulated + sLen) {
            drawNormalizedStroke(
                points = stroke.points,
                color = strokeColor,
                strokeWidthDp = stroke.strokeWidth,
                dashed = stroke.isGuideConstruction
            )
            val last = stroke.points.last()
            tipOffset = Offset(last.x * size.width, last.y * size.height)
            accumulated += sLen
        } else {
            val remaining = (targetDist - accumulated).coerceAtLeast(0f)
            val partialPoints = mutableListOf<PointNorm>()
            if (stroke.points.isNotEmpty()) {
                partialPoints.add(stroke.points.first())
            }
            var segAccum = 0f
            for (i in 1 until stroke.points.size) {
                val a = stroke.points[i - 1]
                val b = stroke.points[i]
                val segLen = hypot(b.x - a.x, b.y - a.y).coerceAtLeast(0.0001f)
                if (segAccum + segLen <= remaining) {
                    partialPoints.add(b)
                    segAccum += segLen
                } else {
                    val frac = ((remaining - segAccum) / segLen).coerceIn(0f, 1f)
                    val ix = a.x + (b.x - a.x) * frac
                    val iy = a.y + (b.y - a.y) * frac
                    partialPoints.add(PointNorm(ix, iy))
                    tipOffset = Offset(ix * size.width, iy * size.height)
                    break
                }
            }
            if (partialPoints.size >= 2) {
                drawNormalizedStroke(
                    points = partialPoints,
                    color = strokeColor,
                    strokeWidthDp = stroke.strokeWidth,
                    dashed = stroke.isGuideConstruction
                )
            }
            break
        }
    }
    return tipOffset
}

private fun DrawScope.drawAnimatedHandStylus(
    tip: Offset,
    isResting: Boolean = false
) {
    val alpha = if (isResting) 0.55f else 0.96f

    // Glowing target pulse under nib
    if (!isResting) {
        drawCircle(
            color = Color(0xFFFF5A36).copy(alpha = 0.25f),
            radius = 12.dp.toPx(),
            center = tip
        )
        drawCircle(
            color = Color(0xFFFF5A36),
            radius = 4.dp.toPx(),
            center = tip
        )
    }

    // Draw angled stylus pen and stylized hand gripping it
    rotate(degrees = -34f, pivot = tip) {
        val penW = 10.dp.toPx()
        val penH = 52.dp.toPx()

        // Soft shadow
        drawRoundRect(
            color = Color.Black.copy(alpha = 0.14f * alpha),
            topLeft = Offset(tip.x - penW / 2f + 3.dp.toPx(), tip.y - penH - 5.dp.toPx()),
            size = Size(penW, penH),
            cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx())
        )

        // Stylus nib cone
        val nibPath = Path().apply {
            moveTo(tip.x, tip.y)
            lineTo(tip.x - penW / 2f, tip.y - 12.dp.toPx())
            lineTo(tip.x + penW / 2f, tip.y - 12.dp.toPx())
            close()
        }
        drawPath(nibPath, color = Color(0xFFF59E0B).copy(alpha = alpha))

        // Stylus body (indigo + coral grip band)
        drawRoundRect(
            color = Color(0xFF3E38D6).copy(alpha = alpha),
            topLeft = Offset(tip.x - penW / 2f, tip.y - 12.dp.toPx() - penH),
            size = Size(penW, penH),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
        )
        drawRoundRect(
            color = Color(0xFFFF5A36).copy(alpha = alpha),
            topLeft = Offset(tip.x - penW / 2f, tip.y - 24.dp.toPx()),
            size = Size(penW, 11.dp.toPx()),
            cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
        )

        // Stylized hand/fingers holding the stylus
        val skinColor = Color(0xFFFFD8BE).copy(alpha = alpha)
        val skinOutline = Color(0xFFE09F7D).copy(alpha = alpha)

        // Palm/back of hand
        drawRoundRect(
            color = skinColor,
            topLeft = Offset(tip.x + 2.dp.toPx(), tip.y - 58.dp.toPx()),
            size = Size(28.dp.toPx(), 34.dp.toPx()),
            cornerRadius = CornerRadius(14.dp.toPx(), 14.dp.toPx())
        )
        drawRoundRect(
            color = skinOutline,
            topLeft = Offset(tip.x + 2.dp.toPx(), tip.y - 58.dp.toPx()),
            size = Size(28.dp.toPx(), 34.dp.toPx()),
            cornerRadius = CornerRadius(14.dp.toPx(), 14.dp.toPx()),
            style = Stroke(width = 1.5.dp.toPx())
        )

        // Index finger & thumb pinch
        drawRoundRect(
            color = skinColor,
            topLeft = Offset(tip.x - 6.dp.toPx(), tip.y - 34.dp.toPx()),
            size = Size(20.dp.toPx(), 10.dp.toPx()),
            cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx())
        )
        drawRoundRect(
            color = skinOutline,
            topLeft = Offset(tip.x - 6.dp.toPx(), tip.y - 34.dp.toPx()),
            size = Size(20.dp.toPx(), 10.dp.toPx()),
            cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx()),
            style = Stroke(width = 1.3.dp.toPx())
        )
    }
}

internal fun parseHexColor(hex: String, fallback: Color = Color(0xFF181826)): Color {
    return try {
        val cleaned = hex.removePrefix("#")
        val argb = when (cleaned.length) {
            6 -> 0xFF000000L or cleaned.toLong(16)
            8 -> cleaned.toLong(16)
            else -> return fallback
        }
        Color(argb)
    } catch (_: Exception) {
        fallback
    }
}
