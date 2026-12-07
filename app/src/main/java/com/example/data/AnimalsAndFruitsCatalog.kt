package com.example.data

import com.example.data.TutorialGeometry.circle
import com.example.data.TutorialGeometry.cubic
import com.example.data.TutorialGeometry.line
import com.example.data.TutorialGeometry.oval
import com.example.data.TutorialGeometry.poly
import com.example.data.TutorialGeometry.quad
import com.example.model.DrawingCategory
import com.example.model.DrawingStep
import com.example.model.DrawingTutorial

internal object AnimalsAndFruitsCatalog {

    val tutorials: List<DrawingTutorial> = listOf(
        // ==================== HEWAN ====================
        DrawingTutorial(
            id = "hewan_kucing",
            title = "Kucing Lucu",
            category = DrawingCategory.HEWAN,
            subtitle = "Kepala bulat, telinga runcing, kumis imut",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Kepala", "Gambar oval agak lebar di tengah kanvas sebagai kepala kucing.", listOf(
                    oval(0.50f, 0.52f, 0.25f, 0.21f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga Kucing", "Tambahkan dua segitiga melengkung di kiri dan kanan atas kepala.", listOf(
                    poly(0.30f to 0.39f, 0.25f to 0.19f, 0.42f to 0.32f),
                    poly(0.58f to 0.32f, 0.75f to 0.19f, 0.70f to 0.39f)
                )),
                DrawingStep(3, "Mata & Hidung", "Gambar dua mata bulat ekspresif dan hidung segitiga kecil di tengah.", listOf(
                    circle(0.40f, 0.50f, 0.042f),
                    circle(0.60f, 0.50f, 0.042f),
                    poly(0.47f to 0.57f, 0.53f to 0.57f, 0.50f to 0.61f, 0.47f to 0.57f, colorHex = "#FF5A36")
                )),
                DrawingStep(4, "Mulut & Kumis", "Tarik senyum huruf 'w' di bawah hidung lalu tambahkan 3 kumis di tiap pipi.", listOf(
                    quad(0.50f, 0.61f, 0.46f, 0.66f, 0.42f, 0.63f),
                    quad(0.50f, 0.61f, 0.54f, 0.66f, 0.58f, 0.63f),
                    line(0.31f, 0.55f, 0.17f, 0.52f),
                    line(0.30f, 0.59f, 0.16f, 0.59f),
                    line(0.69f, 0.55f, 0.83f, 0.52f),
                    line(0.70f, 0.59f, 0.84f, 0.59f)
                )),
                DrawingStep(5, "Badan & Ekor", "Tambahkan lekuk badan mungil dan ekor melengkung manis.", listOf(
                    quad(0.37f, 0.71f, 0.33f, 0.86f, 0.40f, 0.90f),
                    quad(0.63f, 0.71f, 0.67f, 0.86f, 0.60f, 0.90f),
                    line(0.40f, 0.90f, 0.60f, 0.90f),
                    cubic(0.66f, 0.84f, 0.82f, 0.84f, 0.86f, 0.68f, 0.78f, 0.64f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Garis Bantu Kepala", "Buat lingkaran dasar kepala dan garis silang untuk simetri wajah.", listOf(
                    oval(0.50f, 0.48f, 0.24f, 0.21f, colorHex = "#3E38D6", construction = true),
                    line(0.50f, 0.27f, 0.50f, 0.69f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.26f, 0.49f, 0.74f, 0.49f, colorHex = "#3E38D6", width = 2.5f, construction = true)
                )),
                DrawingStep(2, "Kontur Pipi & Telinga", "Gambar pipi berbulu halus dan telinga ganda lengkap dengan bagian dalam.", listOf(
                    quad(0.28f, 0.38f, 0.23f, 0.16f, 0.42f, 0.30f),
                    poly(0.30f to 0.35f, 0.27f to 0.22f, 0.38f to 0.31f, colorHex = "#FF5A36"),
                    quad(0.58f, 0.30f, 0.77f, 0.16f, 0.72f, 0.38f),
                    poly(0.62f to 0.31f, 0.73f to 0.22f, 0.70f to 0.35f, colorHex = "#FF5A36"),
                    quad(0.28f, 0.38f, 0.23f, 0.56f, 0.38f, 0.67f),
                    quad(0.72f, 0.38f, 0.77f, 0.56f, 0.62f, 0.67f)
                )),
                DrawingStep(3, "Mata Almond & Kilau", "Buat mata agak miring dengan pupil besar serta titik cahaya.", listOf(
                    oval(0.40f, 0.47f, 0.055f, 0.045f),
                    circle(0.41f, 0.47f, 0.024f),
                    circle(0.39f, 0.45f, 0.01f, colorHex = "#FF5A36"),
                    oval(0.60f, 0.47f, 0.055f, 0.045f),
                    circle(0.59f, 0.47f, 0.024f),
                    circle(0.57f, 0.45f, 0.01f, colorHex = "#FF5A36")
                )),
                DrawingStep(4, "Hidung, Mulut & Kumis Panjang", "Tambahkan hidung, moncong lembut, dan kumis tiga tingkat.", listOf(
                    poly(0.47f to 0.54f, 0.53f to 0.54f, 0.50f to 0.58f, 0.47f to 0.54f, colorHex = "#FF5A36"),
                    quad(0.50f, 0.58f, 0.45f, 0.63f, 0.41f, 0.59f),
                    quad(0.50f, 0.58f, 0.55f, 0.63f, 0.59f, 0.59f),
                    line(0.30f, 0.53f, 0.14f, 0.49f),
                    line(0.29f, 0.57f, 0.13f, 0.57f),
                    line(0.31f, 0.61f, 0.16f, 0.64f),
                    line(0.70f, 0.53f, 0.86f, 0.49f),
                    line(0.71f, 0.57f, 0.87f, 0.57f),
                    line(0.69f, 0.61f, 0.84f, 0.64f)
                )),
                DrawingStep(5, "Kalung, Kaki Depan & Ekor", "Gambar kerah kalung dengan lonceng, kaki depan, dan ekor berbulu.", listOf(
                    quad(0.38f, 0.67f, 0.50f, 0.72f, 0.62f, 0.67f, colorHex = "#FF5A36"),
                    circle(0.50f, 0.72f, 0.028f, colorHex = "#F59E0B"),
                    quad(0.38f, 0.68f, 0.34f, 0.84f, 0.39f, 0.90f),
                    quad(0.62f, 0.68f, 0.66f, 0.84f, 0.61f, 0.90f),
                    line(0.45f, 0.76f, 0.45f, 0.90f),
                    line(0.55f, 0.76f, 0.55f, 0.90f),
                    line(0.39f, 0.90f, 0.61f, 0.90f),
                    cubic(0.64f, 0.86f, 0.85f, 0.87f, 0.89f, 0.64f, 0.78f, 0.60f)
                )),
                DrawingStep(6, "Garis Belang & Detail Bulu", "Tambahkan corak belang di dahi dan pipi untuk kesan hidup.", listOf(
                    line(0.50f, 0.29f, 0.50f, 0.36f, colorHex = "#3E38D6"),
                    line(0.45f, 0.31f, 0.46f, 0.36f, colorHex = "#3E38D6"),
                    line(0.55f, 0.31f, 0.54f, 0.36f, colorHex = "#3E38D6")
                ))
            )
        ),

        DrawingTutorial(
            id = "hewan_anjing",
            title = "Anjing Ceria",
            category = DrawingCategory.HEWAN,
            subtitle = "Telinga jatuh lucu dan hidung menggemaskan",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Kepala", "Gambar lingkaran di bagian tengah untuk kepala anjing.", listOf(
                    circle(0.50f, 0.48f, 0.21f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga Terkulai", "Gambar dua telinga oval jatuh di samping kiri dan kanan kepala.", listOf(
                    oval(0.27f, 0.49f, 0.08f, 0.16f),
                    oval(0.73f, 0.49f, 0.08f, 0.16f)
                )),
                DrawingStep(3, "Mata & Moncong", "Buat mata bulat dan lingkaran moncong di bagian bawah wajah.", listOf(
                    circle(0.42f, 0.44f, 0.036f),
                    circle(0.58f, 0.44f, 0.036f),
                    oval(0.50f, 0.57f, 0.12f, 0.09f)
                )),
                DrawingStep(4, "Hidung & Lidah", "Gambar hidung oval gelap dan lidah kecil menjulur ramah.", listOf(
                    oval(0.50f, 0.54f, 0.045f, 0.03f, colorHex = "#181826"),
                    line(0.50f, 0.57f, 0.50f, 0.61f),
                    quad(0.43f, 0.60f, 0.50f, 0.64f, 0.57f, 0.60f),
                    quad(0.47f, 0.62f, 0.50f, 0.70f, 0.53f, 0.62f, colorHex = "#FF5A36")
                )),
                DrawingStep(5, "Badan & Ekor", "Tarik garis badan duduk dan ekor kecil yang bergoyang.", listOf(
                    quad(0.38f, 0.67f, 0.34f, 0.85f, 0.40f, 0.90f),
                    quad(0.62f, 0.67f, 0.66f, 0.85f, 0.60f, 0.90f),
                    line(0.40f, 0.90f, 0.60f, 0.90f),
                    quad(0.64f, 0.82f, 0.78f, 0.76f, 0.77f, 0.66f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Konstruksi Kepala & Moncong", "Gambar lingkaran kepala dengan garis bantu vertikal dan oval moncong.", listOf(
                    circle(0.50f, 0.45f, 0.20f, colorHex = "#3E38D6", construction = true),
                    line(0.50f, 0.24f, 0.50f, 0.66f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    oval(0.50f, 0.54f, 0.12f, 0.09f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga Panjang Bergelombang", "Buat telinga jatuh dengan lekukan alami di kedua sisi.", listOf(
                    cubic(0.33f, 0.33f, 0.18f, 0.38f, 0.18f, 0.62f, 0.29f, 0.64f),
                    quad(0.29f, 0.64f, 0.34f, 0.56f, 0.32f, 0.44f),
                    cubic(0.67f, 0.33f, 0.82f, 0.38f, 0.82f, 0.62f, 0.71f, 0.64f),
                    quad(0.71f, 0.64f, 0.66f, 0.56f, 0.68f, 0.44f)
                )),
                DrawingStep(3, "Mata & Alis Ekspresif", "Tambahkan mata bulat, kilau cahaya, dan alis kecil.", listOf(
                    circle(0.42f, 0.42f, 0.038f),
                    circle(0.58f, 0.42f, 0.038f),
                    quad(0.38f, 0.35f, 0.42f, 0.33f, 0.46f, 0.35f),
                    quad(0.54f, 0.35f, 0.58f, 0.33f, 0.62f, 0.35f)
                )),
                DrawingStep(4, "Hidung, Bibir & Lidah", "Lengkapi hidung dengan lubang hidung dan lidah dengan garis tengah.", listOf(
                    oval(0.50f, 0.51f, 0.048f, 0.032f),
                    line(0.50f, 0.54f, 0.50f, 0.58f),
                    quad(0.43f, 0.57f, 0.50f, 0.61f, 0.57f, 0.57f),
                    quad(0.47f, 0.59f, 0.50f, 0.68f, 0.53f, 0.59f, colorHex = "#FF5A36"),
                    line(0.50f, 0.60f, 0.50f, 0.65f, colorHex = "#FF5A36")
                )),
                DrawingStep(5, "Kerah, Kaki & Ekor", "Gambar kerah leher, dua kaki depan dengan jari, dan ekor melengkung.", listOf(
                    quad(0.39f, 0.64f, 0.50f, 0.69f, 0.61f, 0.64f, colorHex = "#0D9488"),
                    quad(0.38f, 0.65f, 0.33f, 0.85f, 0.39f, 0.91f),
                    quad(0.62f, 0.65f, 0.67f, 0.85f, 0.61f, 0.91f),
                    line(0.45f, 0.74f, 0.45f, 0.91f),
                    line(0.55f, 0.74f, 0.55f, 0.91f),
                    line(0.39f, 0.91f, 0.61f, 0.91f),
                    cubic(0.65f, 0.83f, 0.81f, 0.81f, 0.84f, 0.66f, 0.76f, 0.63f)
                ))
            )
        ),

        DrawingTutorial(
            id = "hewan_kelinci",
            title = "Kelinci Menggemaskan",
            category = DrawingCategory.HEWAN,
            subtitle = "Telinga panjang tegak dan pipi tembam",
            beginnerSteps = listOf(
                DrawingStep(1, "Kepala Oval", "Gambar oval di tengah bawah sedikit untuk kepala kelinci.", listOf(
                    oval(0.50f, 0.55f, 0.21f, 0.18f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga Panjang", "Gambar dua telinga panjang menjulang ke atas.", listOf(
                    oval(0.40f, 0.26f, 0.065f, 0.16f),
                    oval(0.60f, 0.26f, 0.065f, 0.16f)
                )),
                DrawingStep(3, "Wajah Imut", "Tambahkan mata bulat, hidung kecil, dan senyum kelinci.", listOf(
                    circle(0.41f, 0.53f, 0.032f),
                    circle(0.59f, 0.53f, 0.032f),
                    poly(0.48f to 0.58f, 0.52f to 0.58f, 0.50f to 0.61f, 0.48f to 0.58f, colorHex = "#FF5A36"),
                    quad(0.50f, 0.61f, 0.47f, 0.64f, 0.44f, 0.62f),
                    quad(0.50f, 0.61f, 0.53f, 0.64f, 0.56f, 0.62f)
                )),
                DrawingStep(4, "Badan & Ekor Bulat", "Tambahkan badan oval di bawah kepala dan ekor kapas bulat.", listOf(
                    oval(0.50f, 0.80f, 0.17f, 0.12f),
                    circle(0.69f, 0.83f, 0.055f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Bentuk Dasar Kepala & Badan", "Gambar dua oval bertumpuk sebagai kerangka kepala dan badan.", listOf(
                    oval(0.50f, 0.52f, 0.20f, 0.17f, colorHex = "#3E38D6", construction = true),
                    oval(0.50f, 0.78f, 0.18f, 0.13f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga Ganda", "Buat sepasang telinga panjang dengan bagian dalam telinga.", listOf(
                    oval(0.39f, 0.25f, 0.068f, 0.16f),
                    oval(0.39f, 0.27f, 0.032f, 0.10f, colorHex = "#FF5A36"),
                    oval(0.61f, 0.25f, 0.068f, 0.16f),
                    oval(0.61f, 0.27f, 0.032f, 0.10f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Mata, Pipi & Gigi Kelinci", "Gambar mata berkilau, hidung, mulut, dan dua gigi kelinci mungil.", listOf(
                    circle(0.41f, 0.50f, 0.036f),
                    circle(0.59f, 0.50f, 0.036f),
                    oval(0.34f, 0.57f, 0.045f, 0.025f, colorHex = "#FF5A36"),
                    oval(0.66f, 0.57f, 0.045f, 0.025f, colorHex = "#FF5A36"),
                    poly(0.48f to 0.55f, 0.52f to 0.55f, 0.50f to 0.58f, 0.48f to 0.55f, colorHex = "#FF5A36"),
                    quad(0.50f, 0.58f, 0.46f, 0.62f, 0.43f, 0.59f),
                    quad(0.50f, 0.58f, 0.54f, 0.62f, 0.57f, 0.59f),
                    poly(0.48f to 0.60f, 0.48f to 0.635f, 0.52f to 0.635f, 0.52f to 0.60f)
                )),
                DrawingStep(4, "Kaki Depan, Kaki Belakang & Ekor", "Tambahkan kaki mungil memegang wortel atau duduk rapi serta ekor kapas.", listOf(
                    oval(0.42f, 0.88f, 0.065f, 0.035f),
                    oval(0.58f, 0.88f, 0.065f, 0.035f),
                    circle(0.71f, 0.82f, 0.055f),
                    line(0.28f, 0.55f, 0.17f, 0.53f),
                    line(0.28f, 0.59f, 0.18f, 0.60f),
                    line(0.72f, 0.55f, 0.83f, 0.53f),
                    line(0.72f, 0.59f, 0.82f, 0.60f)
                ))
            )
        ),

        DrawingTutorial(
            id = "hewan_panda",
            title = "Panda Menggemaskan",
            category = DrawingCategory.HEWAN,
            subtitle = "Lingkaran mata khas dan telinga bulat hitam",
            beginnerSteps = listOf(
                DrawingStep(1, "Kepala Bulat", "Buat lingkaran besar agak lebar di tengah kanvas.", listOf(
                    oval(0.50f, 0.46f, 0.24f, 0.21f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga Bulat", "Gambar dua setengah lingkaran di kiri dan kanan atas kepala.", listOf(
                    circle(0.29f, 0.28f, 0.075f),
                    circle(0.71f, 0.28f, 0.075f)
                )),
                DrawingStep(3, "Lingkaran Mata Panda", "Gambar dua oval miring di wajah lalu beri bola mata di dalamnya.", listOf(
                    oval(0.40f, 0.45f, 0.07f, 0.055f),
                    circle(0.41f, 0.45f, 0.025f, colorHex = "#3E38D6"),
                    oval(0.60f, 0.45f, 0.07f, 0.055f),
                    circle(0.59f, 0.45f, 0.025f, colorHex = "#3E38D6")
                )),
                DrawingStep(4, "Hidung, Mulut & Badan", "Tambahkan hidung mungil, senyum, dan badan panda yang bulat.", listOf(
                    oval(0.50f, 0.54f, 0.04f, 0.025f),
                    quad(0.50f, 0.56f, 0.46f, 0.60f, 0.43f, 0.58f),
                    quad(0.50f, 0.56f, 0.54f, 0.60f, 0.57f, 0.58f),
                    oval(0.50f, 0.78f, 0.22f, 0.14f),
                    oval(0.32f, 0.74f, 0.06f, 0.09f),
                    oval(0.68f, 0.74f, 0.06f, 0.09f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Kerangka Kepala & Badan", "Buat lingkaran kepala dan oval badan yang lebih besar di bawahnya.", listOf(
                    oval(0.50f, 0.43f, 0.23f, 0.20f, colorHex = "#3E38D6", construction = true),
                    oval(0.50f, 0.76f, 0.23f, 0.16f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga & Garis Bahu", "Tambahkan telinga bulat serta garis lengkung pemisah warna bahu.", listOf(
                    circle(0.30f, 0.26f, 0.075f),
                    circle(0.70f, 0.26f, 0.075f),
                    quad(0.32f, 0.66f, 0.50f, 0.72f, 0.68f, 0.66f)
                )),
                DrawingStep(3, "Bercak Mata & Pupil", "Gambar bercak oval miring di sekitar mata dengan pupil berkilau.", listOf(
                    oval(0.40f, 0.43f, 0.072f, 0.056f),
                    circle(0.41f, 0.43f, 0.024f, colorHex = "#3E38D6"),
                    oval(0.60f, 0.43f, 0.072f, 0.056f),
                    circle(0.59f, 0.43f, 0.024f, colorHex = "#3E38D6")
                )),
                DrawingStep(4, "Hidung & Senyum", "Gambar hidung segitiga membulat dan ekspresi tersenyum.", listOf(
                    oval(0.50f, 0.51f, 0.042f, 0.026f),
                    line(0.50f, 0.535f, 0.50f, 0.56f),
                    quad(0.50f, 0.56f, 0.45f, 0.59f, 0.42f, 0.56f),
                    quad(0.50f, 0.56f, 0.55f, 0.59f, 0.58f, 0.56f)
                )),
                DrawingStep(5, "Lengan, Kaki & Bambu", "Gambar lengan memeluk batang bambu dan telapak kaki bulat.", listOf(
                    oval(0.31f, 0.72f, 0.065f, 0.10f),
                    oval(0.69f, 0.72f, 0.065f, 0.10f),
                    circle(0.35f, 0.87f, 0.065f),
                    circle(0.65f, 0.87f, 0.065f),
                    line(0.79f, 0.48f, 0.79f, 0.90f, colorHex = "#0D9488", width = 6f),
                    line(0.76f, 0.64f, 0.82f, 0.64f, colorHex = "#0D9488"),
                    quad(0.79f, 0.54f, 0.88f, 0.48f, 0.90f, 0.54f, colorHex = "#0D9488")
                ))
            )
        ),

        DrawingTutorial(
            id = "hewan_burung",
            title = "Burung Berkicau",
            category = DrawingCategory.HEWAN,
            subtitle = "Tubuh melengkung elegan di atas ranting",
            beginnerSteps = listOf(
                DrawingStep(1, "Badan & Kepala", "Gambar oval miring untuk badan dan lingkaran kecil untuk kepala.", listOf(
                    oval(0.46f, 0.55f, 0.18f, 0.13f, colorHex = "#3E38D6", construction = true),
                    circle(0.62f, 0.39f, 0.10f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Paruh & Mata", "Tambahkan paruh segitiga di kanan kepala serta satu mata bulat.", listOf(
                    poly(0.71f to 0.37f, 0.82f to 0.40f, 0.71f to 0.43f, colorHex = "#F59E0B"),
                    circle(0.64f, 0.37f, 0.025f)
                )),
                DrawingStep(3, "Sayap & Ekor", "Gambar sayap melengkung di badan dan ekor panjang di kiri.", listOf(
                    quad(0.36f, 0.50f, 0.47f, 0.66f, 0.58f, 0.52f),
                    quad(0.36f, 0.50f, 0.48f, 0.47f, 0.58f, 0.52f),
                    poly(0.30f to 0.57f, 0.14f to 0.66f, 0.18f to 0.72f, 0.34f to 0.64f)
                )),
                DrawingStep(4, "Kaki & Ranting", "Tambahkan dua kaki tipis yang bertengger di atas ranting pohon.", listOf(
                    line(0.46f, 0.68f, 0.44f, 0.78f),
                    line(0.53f, 0.68f, 0.51f, 0.78f),
                    line(0.18f, 0.80f, 0.84f, 0.76f, colorHex = "#0D9488", width = 5.5f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Siluet Kepala & Tubuh", "Buat sketsa oval tubuh dan lingkaran kepala yang menyatu halus.", listOf(
                    oval(0.46f, 0.55f, 0.18f, 0.13f, colorHex = "#3E38D6", construction = true),
                    circle(0.62f, 0.39f, 0.10f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Kontur Leher, Jambul & Paruh", "Hubungkan kepala ke badan, beri jambul mungil dan paruh dua bagian.", listOf(
                    quad(0.55f, 0.30f, 0.58f, 0.22f, 0.63f, 0.29f),
                    poly(0.71f to 0.37f, 0.84f to 0.40f, 0.71f to 0.43f, colorHex = "#F59E0B"),
                    line(0.71f, 0.40f, 0.81f, 0.40f, colorHex = "#F59E0B"),
                    circle(0.64f, 0.37f, 0.025f)
                )),
                DrawingStep(3, "Sayap Berlapis Bulu", "Gambar sayap dengan garis-garis bulu bertingkat.", listOf(
                    quad(0.35f, 0.49f, 0.48f, 0.68f, 0.60f, 0.51f),
                    quad(0.35f, 0.49f, 0.48f, 0.45f, 0.60f, 0.51f),
                    line(0.40f, 0.54f, 0.51f, 0.57f),
                    line(0.43f, 0.59f, 0.54f, 0.61f)
                )),
                DrawingStep(4, "Ekor & Ranting Berdaun", "Lengkapi ekor kipas, cakar bertengger, dan dua helai daun di ranting.", listOf(
                    poly(0.30f to 0.57f, 0.12f to 0.67f, 0.17f to 0.74f, 0.34f to 0.64f),
                    line(0.28f, 0.62f, 0.15f, 0.70f),
                    line(0.46f, 0.68f, 0.44f, 0.78f),
                    line(0.53f, 0.68f, 0.51f, 0.78f),
                    line(0.15f, 0.80f, 0.86f, 0.76f, colorHex = "#0D9488", width = 5.5f),
                    quad(0.72f, 0.77f, 0.80f, 0.66f, 0.86f, 0.72f, colorHex = "#0D9488"),
                    quad(0.72f, 0.77f, 0.80f, 0.78f, 0.86f, 0.72f, colorHex = "#0D9488")
                ))
            )
        ),

        // ==================== BUAH ====================
        DrawingTutorial(
            id = "buah_apel",
            title = "Apel Segar",
            category = DrawingCategory.BUAH,
            subtitle = "Lengkung apel klasik dengan tangkai dan daun",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Bulat Dasar", "Gambar lingkaran di tengah kanvas sebagai panduan proporsi apel.", listOf(
                    circle(0.50f, 0.56f, 0.25f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Lekukan Atas & Bawah", "Bentuk lekukan khas apel di puncak atas dan bagian bawah.", listOf(
                    cubic(0.50f, 0.35f, 0.30f, 0.27f, 0.20f, 0.54f, 0.35f, 0.78f, colorHex = "#FF5A36"),
                    cubic(0.50f, 0.35f, 0.70f, 0.27f, 0.80f, 0.54f, 0.65f, 0.78f, colorHex = "#FF5A36"),
                    quad(0.35f, 0.78f, 0.50f, 0.83f, 0.65f, 0.78f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Tangkai & Daun", "Tambahkan tangkai melengkung dan sehelai daun segar di atas.", listOf(
                    quad(0.50f, 0.36f, 0.49f, 0.24f, 0.55f, 0.19f),
                    quad(0.51f, 0.27f, 0.64f, 0.17f, 0.70f, 0.25f, colorHex = "#0D9488"),
                    quad(0.51f, 0.27f, 0.63f, 0.32f, 0.70f, 0.25f, colorHex = "#0D9488")
                )),
                DrawingStep(4, "Kilau Cahaya", "Beri lengkungan kilau di sisi kiri agar apel tampak mengilap.", listOf(
                    quad(0.33f, 0.45f, 0.30f, 0.53f, 0.33f, 0.61f, colorHex = "#FF5A36")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Proporsi & Sumbu Tengah", "Buat lingkaran dasar dan garis sumbu miring untuk bentuk organik.", listOf(
                    circle(0.50f, 0.56f, 0.25f, colorHex = "#3E38D6", construction = true),
                    line(0.50f, 0.28f, 0.50f, 0.84f, colorHex = "#3E38D6", width = 2.5f, construction = true)
                )),
                DrawingStep(2, "Kontur Penuh Apel", "Tarik kontur kiri-kanan dengan lekuk cekung atas dan bawah yang seimbang.", listOf(
                    cubic(0.50f, 0.35f, 0.28f, 0.26f, 0.19f, 0.56f, 0.36f, 0.79f, colorHex = "#FF5A36"),
                    cubic(0.50f, 0.35f, 0.72f, 0.26f, 0.81f, 0.56f, 0.64f, 0.79f, colorHex = "#FF5A36"),
                    quad(0.36f, 0.79f, 0.45f, 0.82f, 0.50f, 0.79f, colorHex = "#FF5A36"),
                    quad(0.50f, 0.79f, 0.55f, 0.82f, 0.64f, 0.79f, colorHex = "#FF5A36"),
                    quad(0.43f, 0.37f, 0.50f, 0.40f, 0.57f, 0.37f)
                )),
                DrawingStep(3, "Tangkai & Tulang Daun", "Gambar tangkai bervolume dan daun lengkap dengan garis uratnya.", listOf(
                    quad(0.49f, 0.38f, 0.48f, 0.24f, 0.54f, 0.18f),
                    quad(0.52f, 0.38f, 0.51f, 0.25f, 0.56f, 0.19f),
                    quad(0.52f, 0.26f, 0.66f, 0.16f, 0.73f, 0.25f, colorHex = "#0D9488"),
                    quad(0.52f, 0.26f, 0.64f, 0.33f, 0.73f, 0.25f, colorHex = "#0D9488"),
                    line(0.53f, 0.26f, 0.69f, 0.25f, colorHex = "#0D9488")
                )),
                DrawingStep(4, "Arsir & Kilau 3D", "Tambahkan pantulan cahaya di kiri dan garis arsiran bayangan di kanan bawah.", listOf(
                    quad(0.32f, 0.43f, 0.28f, 0.54f, 0.33f, 0.63f, colorHex = "#FF5A36"),
                    quad(0.67f, 0.65f, 0.64f, 0.72f, 0.58f, 0.76f),
                    quad(0.71f, 0.60f, 0.69f, 0.69f, 0.64f, 0.74f)
                ))
            )
        ),

        DrawingTutorial(
            id = "buah_pisang",
            title = "Pisang Manis",
            category = DrawingCategory.BUAH,
            subtitle = "Lengkungan bulan sabit dengan garis kulit halus",
            beginnerSteps = listOf(
                DrawingStep(1, "Garis Lengkung Utama", "Buat satu lengkungan halus seperti bulan sabit di tengah kanvas.", listOf(
                    quad(0.24f, 0.32f, 0.35f, 0.75f, 0.80f, 0.58f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Kontur Luar & Dalam", "Bentuk sisi atas dan sisi bawah buah pisang dari pangkal ke ujung.", listOf(
                    quad(0.24f, 0.28f, 0.42f, 0.58f, 0.82f, 0.52f, colorHex = "#F59E0B"),
                    quad(0.22f, 0.34f, 0.35f, 0.81f, 0.82f, 0.57f, colorHex = "#F59E0B")
                )),
                DrawingStep(3, "Tangkai & Ujung Pisang", "Rapikan pangkal tangkai di kiri atas dan ujung gelap di kanan.", listOf(
                    poly(0.20f to 0.24f, 0.25f to 0.22f, 0.27f to 0.30f, 0.21f to 0.33f, 0.20f to 0.24f),
                    circle(0.82f, 0.545f, 0.02f)
                )),
                DrawingStep(4, "Garis Punggung Kulit", "Tambahkan satu garis lengkung di tengah untuk memberi dimensi.", listOf(
                    quad(0.26f, 0.33f, 0.40f, 0.69f, 0.80f, 0.55f, colorHex = "#F59E0B")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Kerangka Dua Pisang", "Buat dua garis lengkung bertumpuk untuk menggambar dua buah pisang.", listOf(
                    quad(0.24f, 0.30f, 0.36f, 0.76f, 0.82f, 0.56f, colorHex = "#3E38D6", construction = true),
                    quad(0.28f, 0.26f, 0.45f, 0.65f, 0.84f, 0.42f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Pisang Depan", "Gambar kontur penuh pisang pertama beserta garis rusuk kulitnya.", listOf(
                    quad(0.25f, 0.29f, 0.42f, 0.59f, 0.82f, 0.52f, colorHex = "#F59E0B"),
                    quad(0.22f, 0.35f, 0.35f, 0.82f, 0.82f, 0.57f, colorHex = "#F59E0B"),
                    quad(0.26f, 0.34f, 0.40f, 0.70f, 0.80f, 0.55f, colorHex = "#F59E0B")
                )),
                DrawingStep(3, "Pisang Belakang", "Tambahkan pisang kedua di belakangnya yang menyatu pada tandan.", listOf(
                    quad(0.28f, 0.26f, 0.48f, 0.47f, 0.84f, 0.40f, colorHex = "#F59E0B"),
                    quad(0.55f, 0.53f, 0.72f, 0.50f, 0.84f, 0.44f, colorHex = "#F59E0B")
                )),
                DrawingStep(4, "Tangkai & Bayangan", "Gambar pangkal tandan yang kokoh, ujung pisang, dan arsir bayangan.", listOf(
                    poly(0.19f to 0.21f, 0.27f to 0.19f, 0.29f to 0.29f, 0.21f to 0.32f, 0.19f to 0.21f),
                    circle(0.82f, 0.545f, 0.018f),
                    circle(0.84f, 0.42f, 0.016f),
                    quad(0.34f, 0.74f, 0.48f, 0.74f, 0.62f, 0.68f)
                ))
            )
        ),

        DrawingTutorial(
            id = "buah_stroberi",
            title = "Stroberi Merah",
            category = DrawingCategory.BUAH,
            subtitle = "Bentuk hati dengan kelopak daun dan biji kecil",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Segitiga Membulat", "Gambar bentuk seperti tetesan air terbalik di tengah kanvas.", listOf(
                    cubic(0.50f, 0.28f, 0.22f, 0.28f, 0.24f, 0.68f, 0.50f, 0.84f, colorHex = "#FF5A36"),
                    cubic(0.50f, 0.28f, 0.78f, 0.28f, 0.76f, 0.68f, 0.50f, 0.84f, colorHex = "#FF5A36")
                )),
                DrawingStep(2, "Kelopak Daun", "Buat kelopak daun runcing seperti mahkota di bagian atas.", listOf(
                    poly(0.32f to 0.31f, 0.42f to 0.24f, 0.48f to 0.33f, 0.53f to 0.23f, 0.60f to 0.33f, 0.68f to 0.28f, 0.62f to 0.37f, 0.50f to 0.39f, 0.38f to 0.37f, 0.32f to 0.31f, colorHex = "#0D9488")
                )),
                DrawingStep(3, "Tangkai Kecil", "Tambahkan tangkai pendek di puncak kelopak.", listOf(
                    quad(0.50f, 0.26f, 0.50f, 0.18f, 0.55f, 0.15f, colorHex = "#0D9488")
                )),
                DrawingStep(4, "Bintik Biji", "Sebar titik atau garis pendek kecil sebagai biji stroberi.", listOf(
                    line(0.40f, 0.46f, 0.40f, 0.49f, colorHex = "#F59E0B"),
                    line(0.52f, 0.45f, 0.52f, 0.48f, colorHex = "#F59E0B"),
                    line(0.61f, 0.48f, 0.61f, 0.51f, colorHex = "#F59E0B"),
                    line(0.45f, 0.57f, 0.45f, 0.60f, colorHex = "#F59E0B"),
                    line(0.56f, 0.58f, 0.56f, 0.61f, colorHex = "#F59E0B"),
                    line(0.50f, 0.70f, 0.50f, 0.73f, colorHex = "#F59E0B")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Kerangka Segitiga", "Buat segitiga terbalik melengkung sebagai panduan proporsi buah.", listOf(
                    poly(0.28f to 0.34f, 0.72f to 0.34f, 0.50f to 0.85f, 0.28f to 0.34f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Kontur Organik Buah", "Haluskan sudut menjadi bentuk stroberi yang penuh.", listOf(
                    cubic(0.50f, 0.30f, 0.21f, 0.30f, 0.24f, 0.68f, 0.50f, 0.85f, colorHex = "#FF5A36"),
                    cubic(0.50f, 0.30f, 0.79f, 0.30f, 0.76f, 0.68f, 0.50f, 0.85f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Kelopak Berlapis & Tangkai", "Gambar kelopak daun bertumpuk dengan detail lekukan dan tangkai.", listOf(
                    poly(0.29f to 0.33f, 0.40f to 0.24f, 0.46f to 0.33f, 0.50f to 0.22f, 0.55f to 0.33f, 0.62f to 0.24f, 0.71f to 0.33f, 0.60f to 0.39f, 0.50f to 0.37f, 0.40f to 0.39f, 0.29f to 0.33f, colorHex = "#0D9488"),
                    quad(0.50f, 0.25f, 0.51f, 0.16f, 0.56f, 0.14f, colorHex = "#0D9488")
                )),
                DrawingStep(4, "Biji & Pantulan Cahaya", "Tambahkan pola biji berselang-seling dan garis kilau di sisi kiri.", listOf(
                    quad(0.32f, 0.43f, 0.30f, 0.52f, 0.34f, 0.60f, colorHex = "#FF5A36"),
                    line(0.41f, 0.46f, 0.41f, 0.49f, colorHex = "#F59E0B"),
                    line(0.51f, 0.45f, 0.51f, 0.48f, colorHex = "#F59E0B"),
                    line(0.60f, 0.46f, 0.60f, 0.49f, colorHex = "#F59E0B"),
                    line(0.38f, 0.57f, 0.38f, 0.60f, colorHex = "#F59E0B"),
                    line(0.48f, 0.56f, 0.48f, 0.59f, colorHex = "#F59E0B"),
                    line(0.58f, 0.57f, 0.58f, 0.60f, colorHex = "#F59E0B"),
                    line(0.44f, 0.68f, 0.44f, 0.71f, colorHex = "#F59E0B"),
                    line(0.55f, 0.68f, 0.55f, 0.71f, colorHex = "#F59E0B"),
                    line(0.50f, 0.76f, 0.50f, 0.79f, colorHex = "#F59E0B")
                ))
            )
        ),

        DrawingTutorial(
            id = "buah_jeruk",
            title = "Jeruk Segar",
            category = DrawingCategory.BUAH,
            subtitle = "Buah jeruk utuh beserta irisan segarnya",
            beginnerSteps = listOf(
                DrawingStep(1, "Lingkaran Utama", "Gambar satu lingkaran penuh di tengah kanvas.", listOf(
                    circle(0.50f, 0.55f, 0.24f, colorHex = "#F59E0B")
                )),
                DrawingStep(2, "Tangkai & Daun", "Tambahkan tangkai pendek dan sehelai daun di atas lingkaran.", listOf(
                    line(0.50f, 0.31f, 0.50f, 0.22f, colorHex = "#0D9488"),
                    quad(0.50f, 0.25f, 0.63f, 0.16f, 0.70f, 0.24f, colorHex = "#0D9488"),
                    quad(0.50f, 0.25f, 0.62f, 0.31f, 0.70f, 0.24f, colorHex = "#0D9488")
                )),
                DrawingStep(3, "Pori Kulit Jeruk", "Tambahkan beberapa titik kecil sebagai tekstur kulit jeruk.", listOf(
                    circle(0.38f, 0.48f, 0.008f, colorHex = "#FF5A36"),
                    circle(0.44f, 0.62f, 0.008f, colorHex = "#FF5A36"),
                    circle(0.61f, 0.50f, 0.008f, colorHex = "#FF5A36"),
                    circle(0.57f, 0.67f, 0.008f, colorHex = "#FF5A36")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Jeruk Utuh & Irisan", "Gambar lingkaran jeruk utuh dan setengah lingkaran irisan di depannya.", listOf(
                    circle(0.44f, 0.50f, 0.22f, colorHex = "#F59E0B"),
                    oval(0.62f, 0.70f, 0.18f, 0.16f, 0f, 180f, colorHex = "#F59E0B"),
                    line(0.44f, 0.70f, 0.80f, 0.70f, colorHex = "#F59E0B")
                )),
                DrawingStep(2, "Daun & Urat Daun", "Tambahkan tangkai dan daun jeruk lengkap dengan garis tulang daun.", listOf(
                    line(0.44f, 0.28f, 0.44f, 0.19f, colorHex = "#0D9488"),
                    quad(0.44f, 0.22f, 0.58f, 0.13f, 0.66f, 0.22f, colorHex = "#0D9488"),
                    quad(0.44f, 0.22f, 0.56f, 0.29f, 0.66f, 0.22f, colorHex = "#0D9488"),
                    line(0.45f, 0.22f, 0.63f, 0.22f, colorHex = "#0D9488")
                )),
                DrawingStep(3, "Juring Irisan Jeruk", "Gambar sekat-sekat segitiga di dalam irisan setengah lingkaran.", listOf(
                    line(0.62f, 0.70f, 0.50f, 0.78f, colorHex = "#FF5A36"),
                    line(0.62f, 0.70f, 0.57f, 0.83f, colorHex = "#FF5A36"),
                    line(0.62f, 0.70f, 0.67f, 0.83f, colorHex = "#FF5A36"),
                    line(0.62f, 0.70f, 0.74f, 0.78f, colorHex = "#FF5A36")
                )),
                DrawingStep(4, "Tekstur & Kilau", "Beri bintik pori kulit jeruk dan garis kilau cahaya.", listOf(
                    quad(0.28f, 0.41f, 0.26f, 0.49f, 0.29f, 0.57f, colorHex = "#FF5A36"),
                    circle(0.36f, 0.43f, 0.007f, colorHex = "#FF5A36"),
                    circle(0.52f, 0.40f, 0.007f, colorHex = "#FF5A36"),
                    circle(0.38f, 0.60f, 0.007f, colorHex = "#FF5A36")
                ))
            )
        ),

        DrawingTutorial(
            id = "buah_semangka",
            title = "Semangka Iris",
            category = DrawingCategory.BUAH,
            subtitle = "Potongan segitiga segar dengan kulit hijau dan biji",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Potongan", "Gambar dua garis miring bertemu di atas dan lengkungan di bawah.", listOf(
                    line(0.50f, 0.24f, 0.20f, 0.70f, colorHex = "#FF5A36"),
                    line(0.50f, 0.24f, 0.80f, 0.70f, colorHex = "#FF5A36"),
                    quad(0.20f, 0.70f, 0.50f, 0.86f, 0.80f, 0.70f, colorHex = "#FF5A36")
                )),
                DrawingStep(2, "Kulit Semangka", "Tambahkan lengkungan kedua di bawah sebagai kulit hijau semangka.", listOf(
                    quad(0.20f, 0.70f, 0.50f, 0.93f, 0.80f, 0.70f, colorHex = "#0D9488")
                )),
                DrawingStep(3, "Biji Semangka", "Gambar beberapa biji berbentuk tetesan kecil di daging buah.", listOf(
                    circle(0.43f, 0.54f, 0.014f),
                    circle(0.57f, 0.54f, 0.014f),
                    circle(0.50f, 0.62f, 0.014f),
                    circle(0.39f, 0.66f, 0.014f),
                    circle(0.61f, 0.66f, 0.014f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Segitiga & Lengkung 3D", "Gambar irisan segitiga dengan tambahan ketebalan sisi kanan.", listOf(
                    line(0.46f, 0.22f, 0.18f, 0.68f, colorHex = "#FF5A36"),
                    line(0.46f, 0.22f, 0.74f, 0.68f, colorHex = "#FF5A36"),
                    quad(0.18f, 0.68f, 0.46f, 0.84f, 0.74f, 0.68f, colorHex = "#FF5A36"),
                    line(0.46f, 0.22f, 0.84f, 0.62f, colorHex = "#FF5A36"),
                    line(0.74f, 0.68f, 0.84f, 0.62f, colorHex = "#0D9488")
                )),
                DrawingStep(2, "Lapisan Putih & Kulit Hijau", "Tambahkan dua lapis lengkungan untuk kulit putih dan kulit hijau luar.", listOf(
                    quad(0.18f, 0.68f, 0.46f, 0.88f, 0.74f, 0.68f, colorHex = "#0D9488"),
                    quad(0.18f, 0.71f, 0.46f, 0.93f, 0.74f, 0.71f, colorHex = "#0D9488"),
                    quad(0.74f, 0.71f, 0.81f, 0.67f, 0.84f, 0.62f, colorHex = "#0D9488")
                )),
                DrawingStep(3, "Biji & Detail Tekstur", "Gambar biji tetesan dan garis tekstur ringan pada daging semangka.", listOf(
                    oval(0.41f, 0.50f, 0.012f, 0.02f),
                    oval(0.52f, 0.48f, 0.012f, 0.02f),
                    oval(0.47f, 0.60f, 0.012f, 0.02f),
                    oval(0.35f, 0.64f, 0.012f, 0.02f),
                    oval(0.58f, 0.63f, 0.012f, 0.02f),
                    quad(0.44f, 0.34f, 0.42f, 0.41f, 0.40f, 0.45f, colorHex = "#FF5A36")
                ))
            )
        )
    )
}
