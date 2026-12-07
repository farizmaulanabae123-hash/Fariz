package com.example.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import com.example.model.DifficultyMode
import com.example.model.DrawingStep
import com.example.model.GuideStroke
import com.example.model.PointNorm
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

data class GeneratedAiGuide(
    val title: String,
    val summary: String,
    val steps: List<DrawingStep>
)

class PremiumAiGenerator {

    companion object {
        private const val TAG = "PremiumAiGenerator"
        private const val PRIMARY_TIMEOUT_MS = 25_000L
        private const val FALLBACK_TIMEOUT_MS = 35_000L

        private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
        private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
        private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
            "unavailable",
            "overloaded",
            "high demand",
            "resource exhausted",
            "resource_exhausted",
            "quota",
            "rate limit",
            "too many requests",
            "deadline exceeded"
        )
    }

    private val guideSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Judul singkat subjek gambar dalam bahasa Indonesia, maksimal 40 karakter"),
            "summary" to Schema.string(description = "Ringkasan singkat teknik menggambar subjek ini dalam bahasa Indonesia"),
            "steps" to Schema.array(
                description = "Tahapan menggambar secara berurutan dari bentuk dasar ke detail akhir",
                items = Schema.obj(
                    properties = mapOf(
                        "stepNumber" to Schema.integer(description = "Nomor urut tahap mulai dari 1"),
                        "title" to Schema.string(description = "Judul tahap dalam bahasa Indonesia, misal: Bentuk Dasar Kepala"),
                        "instruction" to Schema.string(description = "Instruksi jelas 1-2 kalimat untuk pengguna"),
                        "strokes" to Schema.array(
                            description = "Garis vektor panduan untuk tahap ini dalam koordinat ternormalisasi 0.08 sampai 0.92",
                            items = Schema.obj(
                                properties = mapOf(
                                    "colorHex" to Schema.string(description = "Warna hex: #3E38D6 untuk garis bantu, #181826 untuk kontur utama, #FF5A36 untuk aksen"),
                                    "guideConstruction" to Schema.boolean(description = "true jika garis bantu tipis/konstruksi awal, false jika garis kontur gambar"),
                                    "points" to Schema.array(
                                        description = "Daftar pasangan koordinat x,y secara berurutan [x1, y1, x2, y2, ...] bernilai 0.08 hingga 0.92",
                                        items = Schema.double()
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    private fun buildConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = guideSchema
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = buildConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = buildConfig(ThinkingLevel.MINIMAL)
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    suspend fun generateTutorialFromImage(
        context: Context,
        imageUri: Uri,
        mode: DifficultyMode
    ): GeneratedAiGuide {
        val bitmap = withContext(Dispatchers.IO) {
            decodeScaledBitmap(context, imageUri, maxDim = 896)
        } ?: throw IllegalArgumentException("Gagal membaca gambar dari galeri.")

        val stageRange = if (mode == DifficultyMode.PEMULA) "4 sampai 5 tahap sederhana" else "6 sampai 7 tahap dengan detail lebih kaya"
        val detailInstruction = if (mode == DifficultyMode.PEMULA) {
            "Gunakan bentuk geometri sederhana agar mudah diikuti pemula, sekitar 2-4 garis per tahap."
        } else {
            "Sertakan garis konstruksi, kontur proporsional, serta detail tekstur/bayangan ringan dalam 3-6 garis per tahap."
        }

        val prompt = content {
            image(bitmap)
            text(
                """
                Analisis gambar ini sebagai guru seni menggambar profesional untuk aplikasi Drawing-Rizz.
                Ubah subjek utama pada gambar menjadi tutorial menggambar bertahap ($stageRange) dalam Bahasa Indonesia.
                $detailInstruction

                Aturan penting koordinat vektor 'points':
                - Setiap 'points' adalah array angka datar [x1, y1, x2, y2, x3, y3, ...] dengan nilai 0.08 hingga 0.92 sesuai posisi sebenarnya subjek pada gambar.
                - Setiap stroke minimal memiliki 4 pasang titik (8 angka) agar kurva terlihat halus saat animasi tangan menggambar mengikutinya.
                - Tahap 1-2: buat bentuk dasar & garis bantu (guideConstruction = true, colorHex = "#3E38D6").
                - Tahap berikutnya: buat kontur utama (guideConstruction = false, colorHex = "#181826") dan aksen/detail akhir (colorHex = "#FF5A36").
                """.trimIndent()
            )
        }

        val jsonString = runWithFallback { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI tidak mengembalikan data panduan.")
        }

        return parseGuideJson(jsonString)
    }

    private fun parseGuideJson(jsonString: String): GeneratedAiGuide {
        val root = JSONObject(jsonString)
        val title = root.optString("title", "Gambar Kustom").trim().take(90).ifBlank { "Gambar Kustom" }
        val summary = root.optString("summary", "Panduan menggambar bertahap dari foto pilihanmu.")
            .trim().take(280).ifBlank { "Panduan menggambar bertahap dari foto pilihanmu." }

        val stepsArray = root.getJSONArray("steps")
        val steps = mutableListOf<DrawingStep>()
        for (i in 0 until stepsArray.length()) {
            val stepObj = stepsArray.getJSONObject(i)
            val stepNum = stepObj.optInt("stepNumber", i + 1)
            val stepTitle = stepObj.optString("title", "Tahap ${i + 1}").trim().take(80)
            val instruction = stepObj.optString("instruction", "Ikuti gerakan tangan pada kanvas.").trim().take(240)
            val strokesArray = stepObj.optJSONArray("strokes")
            val parsedStrokes = mutableListOf<GuideStroke>()
            if (strokesArray != null) {
                for (j in 0 until strokesArray.length()) {
                    val strokeObj = strokesArray.getJSONObject(j)
                    val colorHex = strokeObj.optString("colorHex", "#181826")
                        .takeIf { it.startsWith("#") && (it.length == 7 || it.length == 9) }
                        ?: "#181826"
                    val isConstruction = strokeObj.optBoolean("guideConstruction", false)
                    val ptsArr = strokeObj.optJSONArray("points")
                    val pts = mutableListOf<PointNorm>()
                    if (ptsArr != null) {
                        var k = 0
                        while (k + 1 < ptsArr.length()) {
                            val x = ptsArr.optDouble(k, 0.5).toFloat().coerceIn(0.04f, 0.96f)
                            val y = ptsArr.optDouble(k + 1, 0.5).toFloat().coerceIn(0.04f, 0.96f)
                            pts.add(PointNorm(x, y))
                            k += 2
                        }
                    }
                    if (pts.size >= 2) {
                        parsedStrokes.add(
                            GuideStroke(
                                points = pts,
                                colorHex = colorHex,
                                strokeWidth = if (isConstruction) 3f else 4.5f,
                                isGuideConstruction = isConstruction
                            )
                        )
                    }
                }
            }
            if (parsedStrokes.isNotEmpty()) {
                steps.add(
                    DrawingStep(
                        stepNumber = stepNum,
                        title = stepTitle.ifBlank { "Tahap ${steps.size + 1}" },
                        instruction = instruction.ifBlank { "Ikuti garis panduan pada kanvas." },
                        strokes = parsedStrokes
                    )
                )
            }
        }

        if (steps.isEmpty()) {
            throw IllegalStateException("Panduan gambar yang dihasilkan belum memiliki garis valid. Coba foto yang lebih jelas.")
        }

        return GeneratedAiGuide(title = title, summary = summary, steps = steps)
    }

    private fun decodeScaledBitmap(context: Context, uri: Uri, maxDim: Int): Bitmap? {
        val boundsOptions = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, boundsOptions)
        } ?: return null

        val width = boundsOptions.outWidth
        val height = boundsOptions.outHeight
        if (width <= 0 || height <= 0) return null

        var sampleSize = 1
        while (width / sampleSize > maxDim * 2 || height / sampleSize > maxDim * 2) {
            sampleSize *= 2
        }

        val decodeOptions = BitmapFactory.Options().apply { inSampleSize = sampleSize }
        val decoded = context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, decodeOptions)
        } ?: return null

        val largest = maxOf(decoded.width, decoded.height)
        if (largest <= maxDim) return decoded

        val scale = maxDim.toFloat() / largest.toFloat()
        val targetW = (decoded.width * scale).toInt().coerceAtLeast(1)
        val targetH = (decoded.height * scale).toInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(decoded, targetW, targetH, true).also {
            if (it != decoded) decoded.recycle()
        }
    }
}
