package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class DifficultyMode(val label: String, val shortLabel: String) {
    PEMULA("Mode Pemula", "Pemula"),
    MENENGAH("Mode Menengah", "Menengah");

    companion object {
        fun fromRaw(raw: String?): DifficultyMode =
            entries.firstOrNull { it.name == raw } ?: PEMULA
    }
}

enum class DrawingCategory(val title: String, val description: String) {
    HEWAN("Hewan", "Kucing, anjing, kelinci, panda, burung"),
    BUAH("Buah", "Apel, pisang, stroberi, jeruk, semangka"),
    PEMANDANGAN("Pemandangan", "Gunung, pantai, rumah, matahari terbenam"),
    KARTUN("Kartun", "Karakter lucu dan karakter sederhana"),
    ANIME("Anime", "Wajah anime, rambut, mata, ekspresi"),
    WAJAH_MANUSIA("Wajah Manusia", "Proporsi wajah, mata, hidung, mulut"),
    PREMIUM_AI("Premium AI", "Tutorial otomatis dari gambar kirimanmu");

    companion object {
        fun fromTitle(title: String?): DrawingCategory =
            entries.firstOrNull { it.title == title || it.name == title } ?: PREMIUM_AI
    }
}

data class PointNorm(
    val x: Float,
    val y: Float
)

data class GuideStroke(
    val points: List<PointNorm>,
    val colorHex: String = "#3E38D6",
    val strokeWidth: Float = 4.5f,
    val isGuideConstruction: Boolean = false
)

data class DrawingStep(
    val stepNumber: Int,
    val title: String,
    val instruction: String,
    val strokes: List<GuideStroke>
)

data class DrawingTutorial(
    val id: String,
    val title: String,
    val category: DrawingCategory,
    val subtitle: String,
    val isCustomPremium: Boolean = false,
    val beginnerSteps: List<DrawingStep>,
    val intermediateSteps: List<DrawingStep>
) {
    fun stepsFor(mode: DifficultyMode): List<DrawingStep> =
        when (mode) {
            DifficultyMode.PEMULA -> beginnerSteps
            DifficultyMode.MENENGAH -> intermediateSteps
        }
}

data class UserCanvasStroke(
    val points: List<PointNorm>,
    val colorArgb: Long,
    val strokeWidth: Float
)

@Keep
@IgnoreExtraProperties
data class UserProfileDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val premiumActive: Boolean = false,
    val completedCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FavoriteDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val tutorialId: String = "",
    val title: String = "",
    val category: String = "",
    val difficultyMode: String = DifficultyMode.PEMULA.name,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CustomTutorialDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val category: String = DrawingCategory.PREMIUM_AI.title,
    val difficultyMode: String = DifficultyMode.PEMULA.name,
    val summary: String = "",
    val steps: List<Map<String, Any>> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toDrawingTutorial(): DrawingTutorial {
        val parsedSteps = steps.mapIndexedNotNull { idx, stepMap ->
            val stepNum = (stepMap["stepNumber"] as? Number)?.toInt() ?: (idx + 1)
            val stepTitle = (stepMap["title"] as? String).orEmpty().ifBlank { "Tahap $stepNum" }
            val instruction = (stepMap["instruction"] as? String).orEmpty()
                .ifBlank { "Ikuti garis panduan animasi tangan di kanvas." }
            @Suppress("UNCHECKED_CAST")
            val rawStrokes = stepMap["strokes"] as? List<Map<String, Any>> ?: emptyList()
            val guideStrokes = rawStrokes.mapNotNull { strokeMap ->
                val colorHex = (strokeMap["colorHex"] as? String) ?: "#3E38D6"
                val width = (strokeMap["width"] as? Number)?.toFloat() ?: 4.5f
                val construction = (strokeMap["guideConstruction"] as? Boolean) ?: false
                @Suppress("UNCHECKED_CAST")
                val flatPoints = strokeMap["points"] as? List<Any> ?: emptyList()
                val floats = flatPoints.mapNotNull { (it as? Number)?.toFloat() }
                val pts = mutableListOf<PointNorm>()
                var i = 0
                while (i + 1 < floats.size) {
                    pts.add(
                        PointNorm(
                            x = floats[i].coerceIn(0.02f, 0.98f),
                            y = floats[i + 1].coerceIn(0.02f, 0.98f)
                        )
                    )
                    i += 2
                }
                if (pts.size >= 2) {
                    GuideStroke(
                        points = pts,
                        colorHex = colorHex,
                        strokeWidth = width,
                        isGuideConstruction = construction
                    )
                } else null
            }
            if (guideStrokes.isEmpty()) null
            else DrawingStep(stepNum, stepTitle, instruction, guideStrokes)
        }
        val safeSteps = parsedSteps.ifEmpty {
            listOf(
                DrawingStep(
                    stepNumber = 1,
                    title = "Bentuk Dasar",
                    instruction = "Gambar bentuk dasar subjek di tengah kanvas.",
                    strokes = listOf(
                        GuideStroke(
                            points = listOf(
                                PointNorm(0.3f, 0.3f),
                                PointNorm(0.7f, 0.3f),
                                PointNorm(0.7f, 0.7f),
                                PointNorm(0.3f, 0.7f),
                                PointNorm(0.3f, 0.3f)
                            )
                        )
                    )
                )
            )
        }
        return DrawingTutorial(
            id = "custom_$id",
            title = title,
            category = DrawingCategory.PREMIUM_AI,
            subtitle = summary,
            isCustomPremium = true,
            beginnerSteps = safeSteps,
            intermediateSteps = safeSteps
        )
    }
}

@Keep
@IgnoreExtraProperties
data class SavedDrawingDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val tutorialId: String = "",
    val tutorialTitle: String = "",
    val category: String = "",
    val difficultyMode: String = DifficultyMode.PEMULA.name,
    val completedSteps: Long = 0L,
    val totalSteps: Long = 1L,
    val strokes: List<Map<String, Any>> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toUserCanvasStrokes(): List<UserCanvasStroke> {
        return strokes.mapNotNull { strokeMap ->
            val colorArgb = (strokeMap["colorArgb"] as? Number)?.toLong() ?: 0xFF181826L
            val width = (strokeMap["strokeWidth"] as? Number)?.toFloat() ?: 6f
            @Suppress("UNCHECKED_CAST")
            val flat = strokeMap["points"] as? List<Any> ?: emptyList()
            val floats = flat.mapNotNull { (it as? Number)?.toFloat() }
            val pts = mutableListOf<PointNorm>()
            var i = 0
            while (i + 1 < floats.size) {
                pts.add(PointNorm(floats[i].coerceIn(0f, 1f), floats[i + 1].coerceIn(0f, 1f)))
                i += 2
            }
            if (pts.size >= 2) UserCanvasStroke(pts, colorArgb, width) else null
        }
    }
}
