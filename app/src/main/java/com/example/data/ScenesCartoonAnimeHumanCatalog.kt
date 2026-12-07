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

internal object ScenesCartoonAnimeHumanCatalog {

    val tutorials: List<DrawingTutorial> = listOf(
        // ==================== PEMANDANGAN ====================
        DrawingTutorial(
            id = "pemandangan_gunung",
            title = "Gunung & Awan",
            category = DrawingCategory.PEMANDANGAN,
            subtitle = "Dua puncak gunung megah dengan matahari dan awan",
            beginnerSteps = listOf(
                DrawingStep(1, "Garis Horizon", "Tarik garis lurus mendatar di bagian bawah sebagai batas tanah.", listOf(
                    line(0.10f, 0.72f, 0.90f, 0.72f, colorHex = "#0D9488")
                )),
                DrawingStep(2, "Dua Puncak Gunung", "Gambar segitiga besar di tengah-kiri dan puncak kedua di kanan.", listOf(
                    poly(0.14f to 0.72f, 0.42f to 0.28f, 0.68f to 0.72f),
                    poly(0.50f to 0.72f, 0.72f to 0.38f, 0.88f to 0.72f)
                )),
                DrawingStep(3, "Salju & Matahari", "Beri garis zig-zag salju di puncak dan matahari di langit kanan.", listOf(
                    poly(0.35f to 0.39f, 0.40f to 0.42f, 0.44f to 0.38f, 0.49f to 0.41f, colorHex = "#3E38D6"),
                    circle(0.76f, 0.24f, 0.07f, colorHex = "#F59E0B")
                )),
                DrawingStep(4, "Awan & Sungai", "Gambar awan lembut di kiri atas dan aliran sungai berkelok.", listOf(
                    quad(0.16f, 0.30f, 0.24f, 0.20f, 0.34f, 0.28f, colorHex = "#3E38D6"),
                    line(0.16f, 0.30f, 0.34f, 0.28f, colorHex = "#3E38D6"),
                    quad(0.48f, 0.72f, 0.36f, 0.80f, 0.48f, 0.90f, colorHex = "#3E38D6"),
                    quad(0.55f, 0.72f, 0.46f, 0.80f, 0.60f, 0.90f, colorHex = "#3E38D6")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Horizon & Bukit Depan", "Tarik garis horizon dan lengkungan bukit hijau di bagian depan.", listOf(
                    line(0.08f, 0.70f, 0.92f, 0.70f, colorHex = "#0D9488"),
                    quad(0.08f, 0.76f, 0.30f, 0.68f, 0.52f, 0.78f, colorHex = "#0D9488")
                )),
                DrawingStep(2, "Kontur Puncak & Punggung Gunung", "Gambar dua gunung dan tarik garis punggung gunung dari puncak ke kaki.", listOf(
                    poly(0.12f to 0.70f, 0.42f to 0.24f, 0.68f to 0.70f),
                    quad(0.42f, 0.24f, 0.40f, 0.48f, 0.34f, 0.70f),
                    poly(0.50f to 0.70f, 0.73f to 0.34f, 0.90f to 0.70f),
                    quad(0.73f, 0.34f, 0.72f, 0.52f, 0.66f, 0.70f)
                )),
                DrawingStep(3, "Puncak Salju & Pohon Cemara", "Tambahkan tudung salju dan siluet pohon cemara di kaki gunung.", listOf(
                    poly(0.34f to 0.37f, 0.39f to 0.41f, 0.44f to 0.36f, 0.50f to 0.40f, colorHex = "#3E38D6"),
                    poly(0.18f to 0.76f, 0.21f to 0.62f, 0.24f to 0.76f, colorHex = "#0D9488"),
                    poly(0.25f to 0.76f, 0.28f to 0.65f, 0.31f to 0.76f, colorHex = "#0D9488")
                )),
                DrawingStep(4, "Matahari, Awan & Sungai", "Lengkapi matahari bersinar, awan bertumpuk, dan sungai berkelok.", listOf(
                    circle(0.78f, 0.22f, 0.065f, colorHex = "#F59E0B"),
                    quad(0.14f, 0.28f, 0.22f, 0.17f, 0.32f, 0.26f, colorHex = "#3E38D6"),
                    quad(0.26f, 0.26f, 0.34f, 0.19f, 0.41f, 0.28f, colorHex = "#3E38D6"),
                    line(0.14f, 0.28f, 0.41f, 0.28f, colorHex = "#3E38D6"),
                    quad(0.52f, 0.70f, 0.38f, 0.80f, 0.50f, 0.92f, colorHex = "#3E38D6"),
                    quad(0.60f, 0.70f, 0.50f, 0.80f, 0.64f, 0.92f, colorHex = "#3E38D6")
                ))
            )
        ),

        DrawingTutorial(
            id = "pemandangan_pantai",
            title = "Pantai Tropis",
            category = DrawingCategory.PEMANDANGAN,
            subtitle = "Garis pantai, ombak tenang, dan pohon kelapa",
            beginnerSteps = listOf(
                DrawingStep(1, "Laut & Garis Pantai", "Gambar garis lurus laut dan lengkungan pasir pantai.", listOf(
                    line(0.10f, 0.52f, 0.90f, 0.52f, colorHex = "#3E38D6"),
                    quad(0.10f, 0.68f, 0.45f, 0.70f, 0.88f, 0.86f, colorHex = "#F59E0B")
                )),
                DrawingStep(2, "Matahari & Ombak", "Gambar setengah matahari di cakrawala dan riak ombak.", listOf(
                    oval(0.68f, 0.52f, 0.09f, 0.09f, 180f, 360f, colorHex = "#FF5A36"),
                    quad(0.22f, 0.60f, 0.35f, 0.58f, 0.48f, 0.60f, colorHex = "#3E38D6"),
                    quad(0.55f, 0.64f, 0.68f, 0.62f, 0.80f, 0.64f, colorHex = "#3E38D6")
                )),
                DrawingStep(3, "Batang Pohon Kelapa", "Tarik dua garis melengkung dari kiri bawah ke atas untuk batang kelapa.", listOf(
                    quad(0.24f, 0.86f, 0.21f, 0.60f, 0.34f, 0.34f),
                    quad(0.29f, 0.86f, 0.26f, 0.60f, 0.36f, 0.34f)
                )),
                DrawingStep(4, "Daun Kelapa", "Gambar 5 helai daun melengkung menjuntai dari puncak batang.", listOf(
                    quad(0.35f, 0.34f, 0.22f, 0.26f, 0.14f, 0.36f, colorHex = "#0D9488"),
                    quad(0.35f, 0.34f, 0.26f, 0.20f, 0.34f, 0.16f, colorHex = "#0D9488"),
                    quad(0.35f, 0.34f, 0.46f, 0.20f, 0.54f, 0.30f, colorHex = "#0D9488"),
                    quad(0.35f, 0.34f, 0.46f, 0.32f, 0.52f, 0.44f, colorHex = "#0D9488"),
                    quad(0.35f, 0.34f, 0.25f, 0.40f, 0.20f, 0.48f, colorHex = "#0D9488")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Cakrawala, Garis Pasir & Pulau", "Gambar garis laut, gundukan pulau kecil, dan garis pasir.", listOf(
                    line(0.08f, 0.50f, 0.92f, 0.50f, colorHex = "#3E38D6"),
                    quad(0.70f, 0.50f, 0.80f, 0.43f, 0.90f, 0.50f, colorHex = "#0D9488"),
                    quad(0.08f, 0.66f, 0.44f, 0.70f, 0.88f, 0.88f, colorHex = "#F59E0B")
                )),
                DrawingStep(2, "Matahari & Pantulan Air", "Gambar matahari terbenam beserta garis pantulan cahayanya di laut.", listOf(
                    oval(0.56f, 0.50f, 0.085f, 0.085f, 180f, 360f, colorHex = "#FF5A36"),
                    line(0.50f, 0.54f, 0.62f, 0.54f, colorHex = "#FF5A36"),
                    line(0.52f, 0.58f, 0.60f, 0.58f, colorHex = "#FF5A36"),
                    line(0.54f, 0.62f, 0.58f, 0.62f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Batang Kelapa Beruas & Buah", "Gambar batang melengkung lengkap dengan ruas garis dan dua buah kelapa.", listOf(
                    quad(0.22f, 0.88f, 0.19f, 0.58f, 0.33f, 0.32f),
                    quad(0.28f, 0.88f, 0.24f, 0.58f, 0.36f, 0.32f),
                    circle(0.33f, 0.35f, 0.025f),
                    circle(0.37f, 0.35f, 0.025f)
                )),
                DrawingStep(4, "Pelepah Daun & Bintang Laut", "Tambahkan pelepah daun rindang dan bintang laut di atas pasir.", listOf(
                    quad(0.35f, 0.32f, 0.21f, 0.24f, 0.12f, 0.35f, colorHex = "#0D9488"),
                    quad(0.35f, 0.32f, 0.26f, 0.16f, 0.36f, 0.14f, colorHex = "#0D9488"),
                    quad(0.35f, 0.32f, 0.48f, 0.18f, 0.56f, 0.29f, colorHex = "#0D9488"),
                    quad(0.35f, 0.32f, 0.48f, 0.31f, 0.54f, 0.43f, colorHex = "#0D9488"),
                    quad(0.35f, 0.32f, 0.24f, 0.39f, 0.18f, 0.48f, colorHex = "#0D9488"),
                    poly(0.68f to 0.82f, 0.70f to 0.77f, 0.72f to 0.82f, 0.77f to 0.82f, 0.73f to 0.85f, 0.75f to 0.90f, 0.70f to 0.87f, 0.65f to 0.90f, 0.67f to 0.85f, 0.63f to 0.82f, 0.68f to 0.82f, colorHex = "#FF5A36")
                ))
            )
        ),

        DrawingTutorial(
            id = "pemandangan_rumah",
            title = "Rumah Nyaman",
            category = DrawingCategory.PEMANDANGAN,
            subtitle = "Rumah beratap segitiga dengan pintu, jendela, dan pohon",
            beginnerSteps = listOf(
                DrawingStep(1, "Dinding Rumah", "Gambar persegi panjang di tengah-kiri sebagai dinding rumah.", listOf(
                    poly(0.24f to 0.48f, 0.62f to 0.48f, 0.62f to 0.80f, 0.24f to 0.80f, 0.24f to 0.48f)
                )),
                DrawingStep(2, "Atap & Cerobong", "Gambar atap segitiga di atas dinding dan cerobong asap.", listOf(
                    poly(0.18f to 0.48f, 0.43f to 0.24f, 0.68f to 0.48f, 0.18f to 0.48f, colorHex = "#FF5A36"),
                    poly(0.52f to 0.32f, 0.52f to 0.22f, 0.58f to 0.22f, 0.58f to 0.38f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Pintu & Jendela", "Tambahkan pintu di tengah-kiri dan jendela berkotak di sampingnya.", listOf(
                    poly(0.32f to 0.80f, 0.32f to 0.60f, 0.42f to 0.60f, 0.42f to 0.80f),
                    poly(0.48f to 0.57f, 0.57f to 0.57f, 0.57f to 0.67f, 0.48f to 0.67f, 0.48f to 0.57f),
                    line(0.525f, 0.57f, 0.525f, 0.67f),
                    line(0.48f, 0.62f, 0.57f, 0.62f)
                )),
                DrawingStep(4, "Pohon & Halaman", "Gambar garis tanah serta pohon rindang di samping rumah.", listOf(
                    line(0.10f, 0.80f, 0.90f, 0.80f, colorHex = "#0D9488"),
                    line(0.76f, 0.80f, 0.76f, 0.60f),
                    circle(0.76f, 0.50f, 0.11f, colorHex = "#0D9488")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Bentuk 3D Dinding", "Gambar dinding depan dan sisi samping perspektif rumah.", listOf(
                    poly(0.20f to 0.48f, 0.52f to 0.48f, 0.52f to 0.80f, 0.20f to 0.80f, 0.20f to 0.48f),
                    poly(0.52f to 0.48f, 0.72f to 0.44f, 0.72f to 0.75f, 0.52f to 0.80f)
                )),
                DrawingStep(2, "Atap Miring & Cerobong", "Gambar atap segitiga depan dan bidang miring atap samping.", listOf(
                    poly(0.15f to 0.48f, 0.36f to 0.24f, 0.56f to 0.48f, 0.15f to 0.48f, colorHex = "#FF5A36"),
                    poly(0.36f to 0.24f, 0.60f to 0.22f, 0.76f to 0.44f, 0.56f to 0.48f, colorHex = "#FF5A36"),
                    poly(0.55f to 0.27f, 0.55f to 0.17f, 0.61f to 0.17f, 0.61f to 0.27f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Pintu, Jendela & Jalan Setapak", "Tambahkan pintu, jendela di kedua dinding, dan jalan setapak melengkung.", listOf(
                    poly(0.31f to 0.80f, 0.31f to 0.60f, 0.41f to 0.60f, 0.41f to 0.80f),
                    poly(0.58f to 0.54f, 0.66f to 0.52f, 0.66f to 0.63f, 0.58f to 0.65f, 0.58f to 0.54f),
                    quad(0.31f, 0.80f, 0.24f, 0.87f, 0.18f, 0.92f, colorHex = "#F59E0B"),
                    quad(0.41f, 0.80f, 0.36f, 0.87f, 0.32f, 0.92f, colorHex = "#F59E0B")
                )),
                DrawingStep(4, "Pagar, Pohon & Asap", "Lengkapi dengan pagar kayu, semak, pohon, dan kepulan asap.", listOf(
                    line(0.10f, 0.80f, 0.90f, 0.80f, colorHex = "#0D9488"),
                    line(0.80f, 0.80f, 0.80f, 0.58f),
                    circle(0.80f, 0.47f, 0.10f, colorHex = "#0D9488"),
                    quad(0.58f, 0.16f, 0.62f, 0.11f, 0.66f, 0.13f, colorHex = "#3E38D6")
                ))
            )
        ),

        DrawingTutorial(
            id = "pemandangan_sunset",
            title = "Matahari Terbenam",
            category = DrawingCategory.PEMANDANGAN,
            subtitle = "Siluet bukit, matahari besar, dan burung senja",
            beginnerSteps = listOf(
                DrawingStep(1, "Garis Cakrawala", "Buat garis datar di tengah kanvas sebagai batas laut.", listOf(
                    line(0.10f, 0.56f, 0.90f, 0.56f, colorHex = "#3E38D6")
                )),
                DrawingStep(2, "Matahari Senja", "Gambar setengah lingkaran besar tepat di atas garis cakrawala.", listOf(
                    oval(0.50f, 0.56f, 0.17f, 0.17f, 180f, 360f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Bukit Siluet", "Tambahkan dua bukit melengkung di kiri dan kanan bawah.", listOf(
                    quad(0.08f, 0.68f, 0.24f, 0.52f, 0.44f, 0.72f),
                    quad(0.56f, 0.72f, 0.76f, 0.50f, 0.92f, 0.68f)
                )),
                DrawingStep(4, "Pantulan & Burung", "Tarik garis-garis pantulan cahaya di air dan gambar dua burung senja.", listOf(
                    line(0.36f, 0.62f, 0.64f, 0.62f, colorHex = "#F59E0B"),
                    line(0.41f, 0.68f, 0.59f, 0.68f, colorHex = "#F59E0B"),
                    line(0.45f, 0.74f, 0.55f, 0.74f, colorHex = "#F59E0B"),
                    quad(0.24f, 0.28f, 0.27f, 0.25f, 0.30f, 0.29f),
                    quad(0.30f, 0.29f, 0.33f, 0.25f, 0.36f, 0.28f),
                    quad(0.66f, 0.23f, 0.69f, 0.20f, 0.71f, 0.24f),
                    quad(0.71f, 0.24f, 0.74f, 0.20f, 0.76f, 0.23f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Cakrawala & Matahari Besar", "Gambar garis air dan bola matahari senja yang besar.", listOf(
                    line(0.08f, 0.55f, 0.92f, 0.55f, colorHex = "#3E38D6"),
                    oval(0.50f, 0.55f, 0.18f, 0.18f, 180f, 360f, colorHex = "#FF5A36")
                )),
                DrawingStep(2, "Tanjung & Perahu Layar", "Gambar siluet tanjung di kedua sisi dan perahu layar mungil di kejauhan.", listOf(
                    quad(0.08f, 0.68f, 0.24f, 0.50f, 0.44f, 0.74f),
                    quad(0.56f, 0.74f, 0.78f, 0.48f, 0.92f, 0.68f),
                    poly(0.68f to 0.55f, 0.77f to 0.55f, 0.75f to 0.58f, 0.70f to 0.58f, 0.68f to 0.55f),
                    poly(0.72f to 0.55f, 0.72f to 0.46f, 0.76f to 0.54f)
                )),
                DrawingStep(3, "Awan Senja & Sinar", "Gambar garis awan tipis melintang dan pancaran sinar matahari.", listOf(
                    quad(0.14f, 0.34f, 0.28f, 0.30f, 0.42f, 0.34f, colorHex = "#F59E0B"),
                    quad(0.58f, 0.31f, 0.72f, 0.27f, 0.86f, 0.32f, colorHex = "#F59E0B")
                )),
                DrawingStep(4, "Riak Pantulan & Kawanan Burung", "Tambahkan pantulan beriak di permukaan air dan tiga burung terbang.", listOf(
                    line(0.35f, 0.60f, 0.65f, 0.60f, colorHex = "#F59E0B"),
                    line(0.39f, 0.66f, 0.61f, 0.66f, colorHex = "#F59E0B"),
                    line(0.43f, 0.72f, 0.57f, 0.72f, colorHex = "#F59E0B"),
                    line(0.46f, 0.78f, 0.54f, 0.78f, colorHex = "#F59E0B"),
                    quad(0.24f, 0.24f, 0.27f, 0.21f, 0.30f, 0.25f),
                    quad(0.30f, 0.25f, 0.33f, 0.21f, 0.36f, 0.24f),
                    quad(0.38f, 0.20f, 0.40f, 0.18f, 0.42f, 0.21f),
                    quad(0.42f, 0.21f, 0.44f, 0.18f, 0.46f, 0.20f)
                ))
            )
        ),

        // ==================== KARTUN ====================
        DrawingTutorial(
            id = "kartun_lucu",
            title = "Karakter Lucu",
            category = DrawingCategory.KARTUN,
            subtitle = "Maskot chibi ceria dengan topi beruang",
            beginnerSteps = listOf(
                DrawingStep(1, "Kepala Bulat Besar", "Gambar lingkaran besar proporsi chibi di bagian atas-tengah.", listOf(
                    circle(0.50f, 0.42f, 0.21f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Telinga Topi Bulat", "Tambahkan dua telinga bulat lucu di atas kepala.", listOf(
                    circle(0.32f, 0.24f, 0.065f, colorHex = "#FF5A36"),
                    circle(0.68f, 0.24f, 0.065f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Mata Berkilau & Senyum", "Gambar mata bulat besar, pipi merona, dan senyum lebar.", listOf(
                    circle(0.41f, 0.41f, 0.036f),
                    circle(0.59f, 0.41f, 0.036f),
                    oval(0.35f, 0.48f, 0.035f, 0.02f, colorHex = "#FF5A36"),
                    oval(0.65f, 0.48f, 0.035f, 0.02f, colorHex = "#FF5A36"),
                    quad(0.45f, 0.48f, 0.50f, 0.54f, 0.55f, 0.48f)
                )),
                DrawingStep(4, "Badan Mungil & Lambaian", "Tambahkan badan kecil proporsi chibi dan satu tangan melambai.", listOf(
                    poly(0.39f to 0.62f, 0.36f to 0.82f, 0.64f to 0.82f, 0.61f to 0.62f),
                    quad(0.39f, 0.65f, 0.26f, 0.58f, 0.25f, 0.50f),
                    quad(0.61f, 0.65f, 0.70f, 0.74f, 0.66f, 0.79f),
                    oval(0.44f, 0.86f, 0.05f, 0.035f),
                    oval(0.56f, 0.86f, 0.05f, 0.035f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Proporsi Chibi 1:1", "Buat lingkaran kepala besar dan oval badan mungil di bawahnya.", listOf(
                    circle(0.50f, 0.40f, 0.21f, colorHex = "#3E38D6", construction = true),
                    oval(0.50f, 0.73f, 0.13f, 0.12f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Hoodie Telinga & Poni", "Gambar lengkungan hoodie dengan telinga beruang serta poni rambut.", listOf(
                    circle(0.32f, 0.22f, 0.068f, colorHex = "#FF5A36"),
                    circle(0.68f, 0.22f, 0.068f, colorHex = "#FF5A36"),
                    poly(0.35f to 0.34f, 0.41f to 0.27f, 0.46f to 0.35f, 0.52f to 0.26f, 0.58f to 0.35f, 0.65f to 0.31f)
                )),
                DrawingStep(3, "Ekspresi Ceria", "Gambar mata kartun berbinar, alis, rona pipi, dan senyum terbuka.", listOf(
                    oval(0.41f, 0.42f, 0.036f, 0.044f),
                    oval(0.59f, 0.42f, 0.036f, 0.044f),
                    quad(0.37f, 0.35f, 0.41f, 0.33f, 0.45f, 0.35f),
                    quad(0.55f, 0.35f, 0.59f, 0.33f, 0.63f, 0.35f),
                    quad(0.45f, 0.49f, 0.50f, 0.56f, 0.55f, 0.49f),
                    line(0.45f, 0.49f, 0.55f, 0.49f)
                )),
                DrawingStep(4, "Pakaian, Tangan & Bintang", "Gambar saku hoodie, tangan melambai dengan bintang, serta sepatu.", listOf(
                    poly(0.38f to 0.60f, 0.35f to 0.82f, 0.65f to 0.82f, 0.62f to 0.60f),
                    poly(0.43f to 0.70f, 0.57f to 0.70f, 0.55f to 0.78f, 0.45f to 0.78f, 0.43f to 0.70f, colorHex = "#FF5A36"),
                    quad(0.38f, 0.63f, 0.25f, 0.56f, 0.24f, 0.48f),
                    quad(0.62f, 0.63f, 0.72f, 0.72f, 0.67f, 0.78f),
                    oval(0.44f, 0.86f, 0.055f, 0.038f),
                    oval(0.56f, 0.86f, 0.055f, 0.038f),
                    circle(0.21f, 0.42f, 0.028f, colorHex = "#F59E0B")
                ))
            )
        ),

        DrawingTutorial(
            id = "kartun_sederhana",
            title = "Karakter Sederhana",
            category = DrawingCategory.KARTUN,
            subtitle = "Robot ramah dari bentuk kotak dan lingkaran",
            beginnerSteps = listOf(
                DrawingStep(1, "Kepala Kotak", "Gambar kotak membulat di tengah atas dan antena kecil.", listOf(
                    poly(0.34f to 0.28f, 0.66f to 0.28f, 0.66f to 0.50f, 0.34f to 0.50f, 0.34f to 0.28f, colorHex = "#3E38D6"),
                    line(0.50f, 0.28f, 0.50f, 0.18f, colorHex = "#FF5A36"),
                    circle(0.50f, 0.16f, 0.025f, colorHex = "#FF5A36")
                )),
                DrawingStep(2, "Layar Wajah", "Tambahkan dua mata bundar dan senyum ramah di dalam kepala.", listOf(
                    circle(0.42f, 0.37f, 0.032f),
                    circle(0.58f, 0.37f, 0.032f),
                    quad(0.42f, 0.43f, 0.50f, 0.47f, 0.58f, 0.43f)
                )),
                DrawingStep(3, "Badan & Tombol", "Gambar kotak badan dan lingkaran tombol hati di dada.", listOf(
                    poly(0.36f to 0.53f, 0.64f to 0.53f, 0.64f to 0.77f, 0.36f to 0.77f, 0.36f to 0.53f),
                    circle(0.50f, 0.64f, 0.048f, colorHex = "#0D9488")
                )),
                DrawingStep(4, "Lengan & Kaki", "Tambahkan dua lengan melengkung dan dua kaki kotak.", listOf(
                    quad(0.36f, 0.58f, 0.24f, 0.62f, 0.26f, 0.71f),
                    quad(0.64f, 0.58f, 0.76f, 0.62f, 0.74f, 0.71f),
                    poly(0.40f to 0.77f, 0.40f to 0.88f, 0.47f to 0.88f, 0.47f to 0.77f),
                    poly(0.53f to 0.77f, 0.53f to 0.88f, 0.60f to 0.88f, 0.60f to 0.77f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Konstruksi Kepala & Leher", "Gambar kotak kepala, telinga penutup samping, dan antena.", listOf(
                    poly(0.33f to 0.26f, 0.67f to 0.26f, 0.67f to 0.49f, 0.33f to 0.49f, 0.33f to 0.26f, colorHex = "#3E38D6"),
                    poly(0.28f to 0.33f, 0.33f to 0.33f, 0.33f to 0.43f, 0.28f to 0.43f, 0.28f to 0.33f),
                    poly(0.67f to 0.33f, 0.72f to 0.33f, 0.72f to 0.43f, 0.67f to 0.43f, 0.67f to 0.33f),
                    line(0.50f, 0.26f, 0.50f, 0.16f, colorHex = "#FF5A36"),
                    circle(0.50f, 0.14f, 0.025f, colorHex = "#FF5A36")
                )),
                DrawingStep(2, "Visor & Ekspresi Digital", "Buat layar visor di wajah dan mata bercahaya.", listOf(
                    poly(0.37f to 0.30f, 0.63f to 0.30f, 0.63f to 0.45f, 0.37f to 0.45f, 0.37f to 0.30f),
                    oval(0.43f, 0.36f, 0.026f, 0.034f, colorHex = "#0D9488"),
                    oval(0.57f, 0.36f, 0.026f, 0.034f, colorHex = "#0D9488"),
                    quad(0.44f, 0.40f, 0.50f, 0.44f, 0.56f, 0.40f, colorHex = "#0D9488")
                )),
                DrawingStep(3, "Panel Badan", "Gambar badan robot dengan panel indikator energi di dada.", listOf(
                    poly(0.35f to 0.52f, 0.65f to 0.52f, 0.65f to 0.77f, 0.35f to 0.77f, 0.35f to 0.52f),
                    poly(0.41f to 0.58f, 0.59f to 0.58f, 0.59f to 0.69f, 0.41f to 0.69f, 0.41f to 0.58f, colorHex = "#3E38D6"),
                    line(0.45f, 0.635f, 0.55f, 0.635f, colorHex = "#FF5A36")
                )),
                DrawingStep(4, "Lengan Penjepit & Kaki", "Tambahkan lengan beruas, tangan penjepit, dan kaki kokoh.", listOf(
                    quad(0.35f, 0.57f, 0.23f, 0.61f, 0.24f, 0.71f),
                    quad(0.65f, 0.57f, 0.77f, 0.61f, 0.76f, 0.71f),
                    circle(0.24f, 0.73f, 0.025f),
                    circle(0.76f, 0.73f, 0.025f),
                    poly(0.39f to 0.77f, 0.39f to 0.89f, 0.47f to 0.89f, 0.47f to 0.77f),
                    poly(0.53f to 0.77f, 0.53f to 0.89f, 0.61f to 0.89f, 0.61f to 0.77f)
                ))
            )
        ),

        // ==================== ANIME ====================
        DrawingTutorial(
            id = "anime_wajah",
            title = "Wajah Anime",
            category = DrawingCategory.ANIME,
            subtitle = "6 tahap lengkap dari bentuk kepala hingga detail rambut",
            beginnerSteps = listOf(
                DrawingStep(
                    stepNumber = 1,
                    title = "Membuat bentuk dasar kepala",
                    instruction = "Gambar lingkaran atas lalu tarik garis pipi meruncing ke dagu yang lembut.",
                    strokes = listOf(
                        circle(0.50f, 0.40f, 0.21f, colorHex = "#3E38D6", construction = true),
                        quad(0.29f, 0.42f, 0.31f, 0.64f, 0.50f, 0.73f),
                        quad(0.71f, 0.42f, 0.69f, 0.64f, 0.50f, 0.73f)
                    )
                ),
                DrawingStep(
                    stepNumber = 2,
                    title = "Membuat garis bantu wajah",
                    instruction = "Tarik garis vertikal di tengah dan dua garis horizontal untuk posisi mata serta hidung.",
                    strokes = listOf(
                        line(0.50f, 0.19f, 0.50f, 0.73f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                        line(0.30f, 0.48f, 0.70f, 0.48f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                        line(0.36f, 0.59f, 0.64f, 0.59f, colorHex = "#3E38D6", width = 2.5f, construction = true)
                    )
                ),
                DrawingStep(
                    stepNumber = 3,
                    title = "Menggambar mata dan alis",
                    instruction = "Gambar kelopak atas melengkung tebal, iris bulat besar, dan alis tipis di atasnya.",
                    strokes = listOf(
                        quad(0.34f, 0.46f, 0.39f, 0.43f, 0.45f, 0.46f, width = 5.5f),
                        oval(0.40f, 0.49f, 0.036f, 0.044f, colorHex = "#3E38D6"),
                        quad(0.35f, 0.39f, 0.40f, 0.37f, 0.46f, 0.39f),
                        quad(0.55f, 0.46f, 0.61f, 0.43f, 0.66f, 0.46f, width = 5.5f),
                        oval(0.60f, 0.49f, 0.036f, 0.044f, colorHex = "#3E38D6"),
                        quad(0.54f, 0.39f, 0.60f, 0.37f, 0.65f, 0.39f)
                    )
                ),
                DrawingStep(
                    stepNumber = 4,
                    title = "Menggambar hidung dan mulut",
                    instruction = "Buat titik/garis hidung kecil dan lengkungan senyum tipis di bawahnya.",
                    strokes = listOf(
                        line(0.50f, 0.57f, 0.49f, 0.60f),
                        quad(0.45f, 0.65f, 0.50f, 0.67f, 0.55f, 0.65f, colorHex = "#FF5A36")
                    )
                ),
                DrawingStep(
                    stepNumber = 5,
                    title = "Menggambar rambut",
                    instruction = "Gambar poni runcing menutupi dahi serta helaian rambut di kiri dan kanan.",
                    strokes = listOf(
                        poly(0.27f to 0.44f, 0.32f to 0.25f, 0.39f to 0.38f, 0.46f to 0.24f, 0.51f to 0.39f, 0.58f to 0.25f, 0.64f to 0.38f, 0.70f to 0.26f, 0.73f to 0.44f),
                        quad(0.27f, 0.42f, 0.22f, 0.62f, 0.29f, 0.78f),
                        quad(0.73f, 0.42f, 0.78f, 0.62f, 0.71f, 0.78f)
                    )
                ),
                DrawingStep(
                    stepNumber = 6,
                    title = "Menambahkan detail dan menyelesaikan gambar",
                    instruction = "Tambahkan leher, kerah baju, telinga, dan kilau cahaya di mata.",
                    strokes = listOf(
                        line(0.43f, 0.71f, 0.42f, 0.85f),
                        line(0.57f, 0.71f, 0.58f, 0.85f),
                        poly(0.32f to 0.88f, 0.42f to 0.84f, 0.50f to 0.90f, 0.58f to 0.84f, 0.68f to 0.88f, colorHex = "#3E38D6"),
                        circle(0.39f, 0.47f, 0.01f, colorHex = "#FF5A36"),
                        circle(0.59f, 0.47f, 0.01f, colorHex = "#FF5A36")
                    )
                )
            ),
            intermediateSteps = listOf(
                DrawingStep(
                    stepNumber = 1,
                    title = "Membuat bentuk dasar kepala",
                    instruction = "Buat lingkaran proporsional dan garis rahang anime yang tegas menuju dagu.",
                    strokes = listOf(
                        circle(0.50f, 0.39f, 0.21f, colorHex = "#3E38D6", construction = true),
                        quad(0.29f, 0.40f, 0.31f, 0.63f, 0.50f, 0.73f),
                        quad(0.71f, 0.40f, 0.69f, 0.63f, 0.50f, 0.73f)
                    )
                ),
                DrawingStep(
                    stepNumber = 2,
                    title = "Membuat garis bantu wajah",
                    instruction = "Tandai garis tengah, garis mata, pangkal hidung, dan garis mulut dengan rapi.",
                    strokes = listOf(
                        line(0.50f, 0.18f, 0.50f, 0.73f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                        line(0.30f, 0.47f, 0.70f, 0.47f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                        line(0.35f, 0.58f, 0.65f, 0.58f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                        line(0.41f, 0.65f, 0.59f, 0.65f, colorHex = "#3E38D6", width = 2.5f, construction = true)
                    )
                ),
                DrawingStep(
                    stepNumber = 3,
                    title = "Menggambar mata dan alis",
                    instruction = "Gambar bulu mata ganda, lipatan kelopak, iris, pupil, serta alis ekspresif.",
                    strokes = listOf(
                        quad(0.33f, 0.46f, 0.39f, 0.42f, 0.45f, 0.46f, width = 6f),
                        quad(0.35f, 0.41f, 0.40f, 0.39f, 0.44f, 0.41f, width = 2.5f),
                        oval(0.40f, 0.49f, 0.036f, 0.045f, colorHex = "#3E38D6"),
                        circle(0.40f, 0.49f, 0.015f),
                        quad(0.34f, 0.37f, 0.40f, 0.35f, 0.46f, 0.38f),
                        quad(0.55f, 0.46f, 0.61f, 0.42f, 0.67f, 0.46f, width = 6f),
                        quad(0.56f, 0.41f, 0.60f, 0.39f, 0.65f, 0.41f, width = 2.5f),
                        oval(0.60f, 0.49f, 0.036f, 0.045f, colorHex = "#3E38D6"),
                        circle(0.60f, 0.49f, 0.015f),
                        quad(0.54f, 0.38f, 0.60f, 0.35f, 0.66f, 0.37f)
                    )
                ),
                DrawingStep(
                    stepNumber = 4,
                    title = "Menggambar hidung dan mulut",
                    instruction = "Buat bayangan kecil hidung dan garis bibir atas-bawah yang halus.",
                    strokes = listOf(
                        poly(0.50f to 0.55f, 0.485f to 0.59f, 0.51f to 0.595f),
                        quad(0.45f, 0.64f, 0.50f, 0.67f, 0.55f, 0.64f, colorHex = "#FF5A36"),
                        line(0.48f, 0.69f, 0.52f, 0.69f, colorHex = "#FF5A36")
                    )
                ),
                DrawingStep(
                    stepNumber = 5,
                    title = "Menggambar rambut",
                    instruction = "Bentuk mahkota rambut di atas garis kepala, poni bertumpuk, dan rambut samping.",
                    strokes = listOf(
                        quad(0.24f, 0.45f, 0.28f, 0.14f, 0.50f, 0.14f),
                        quad(0.50f, 0.14f, 0.72f, 0.14f, 0.76f, 0.45f),
                        poly(0.27f to 0.44f, 0.33f to 0.24f, 0.39f to 0.40f, 0.45f to 0.22f, 0.50f to 0.41f, 0.56f to 0.23f, 0.62f to 0.40f, 0.68f to 0.25f, 0.73f to 0.44f),
                        cubic(0.24f, 0.45f, 0.18f, 0.65f, 0.22f, 0.79f, 0.31f, 0.85f),
                        cubic(0.76f, 0.45f, 0.82f, 0.65f, 0.78f, 0.79f, 0.69f, 0.85f)
                    )
                ),
                DrawingStep(
                    stepNumber = 6,
                    title = "Menambahkan detail dan menyelesaikan gambar",
                    instruction = "Tambahkan leher, tulang selangka, kerah seragam, serta rona pipi.",
                    strokes = listOf(
                        line(0.43f, 0.71f, 0.42f, 0.86f),
                        line(0.57f, 0.71f, 0.58f, 0.86f),
                        poly(0.30f to 0.90f, 0.42f to 0.84f, 0.50f to 0.91f, 0.58f to 0.84f, 0.70f to 0.90f, colorHex = "#3E38D6"),
                        line(0.35f, 0.54f, 0.38f, 0.52f, colorHex = "#FF5A36"),
                        line(0.38f, 0.54f, 0.41f, 0.52f, colorHex = "#FF5A36"),
                        line(0.60f, 0.54f, 0.63f, 0.52f, colorHex = "#FF5A36"),
                        line(0.63f, 0.54f, 0.66f, 0.52f, colorHex = "#FF5A36")
                    )
                )
            )
        ),

        DrawingTutorial(
            id = "anime_rambut",
            title = "Rambut Anime",
            category = DrawingCategory.ANIME,
            subtitle = "Aliran helaian rambut dinamis dari pusaran kepala",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Kepala Dasar", "Gambar oval kepala sebagai landasan volume rambut.", listOf(
                    oval(0.50f, 0.50f, 0.20f, 0.23f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Pusaran & Poni Tengah", "Tandai titik pusaran di atas dan gambar poni lancip ke dahi.", listOf(
                    circle(0.50f, 0.24f, 0.02f, colorHex = "#FF5A36", construction = true),
                    poly(0.30f to 0.45f, 0.39f to 0.28f, 0.45f to 0.47f, 0.50f to 0.26f, 0.55f to 0.47f, 0.62f to 0.28f, 0.70f to 0.45f)
                )),
                DrawingStep(3, "Volume Rambut Luar", "Gambar lengkungan rambut luar lebih tinggi daripada lingkaran kepala.", listOf(
                    cubic(0.24f, 0.58f, 0.20f, 0.16f, 0.45f, 0.14f, 0.50f, 0.16f),
                    cubic(0.50f, 0.16f, 0.55f, 0.14f, 0.80f, 0.16f, 0.76f, 0.58f)
                )),
                DrawingStep(4, "Helaian Samping & Kilau", "Tambahkan ujung rambut yang jatuh ke bahu dan garis kilau rambut.", listOf(
                    quad(0.24f, 0.58f, 0.22f, 0.74f, 0.30f, 0.84f),
                    quad(0.76f, 0.58f, 0.78f, 0.74f, 0.70f, 0.84f),
                    quad(0.38f, 0.33f, 0.50f, 0.30f, 0.62f, 0.33f, colorHex = "#FF5A36")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Siluet Kepala & Leher", "Sketsa kepala dan leher untuk menentukan jatuhnya rambut.", listOf(
                    oval(0.50f, 0.50f, 0.19f, 0.22f, colorHex = "#3E38D6", construction = true),
                    line(0.43f, 0.71f, 0.43f, 0.84f, colorHex = "#3E38D6", construction = true),
                    line(0.57f, 0.71f, 0.57f, 0.84f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Lapisan Poni Depan", "Buat poni yang terbagi dalam kelompok besar dan kecil.", listOf(
                    poly(0.29f to 0.46f, 0.37f to 0.27f, 0.43f to 0.49f, 0.50f to 0.25f, 0.56f to 0.49f, 0.63f to 0.27f, 0.71f to 0.46f)
                )),
                DrawingStep(3, "Mahkota & Rambut Melambai", "Tambahkan lengkungan luar dengan beberapa helai tipis melayang.", listOf(
                    cubic(0.23f, 0.56f, 0.18f, 0.15f, 0.44f, 0.13f, 0.50f, 0.15f),
                    cubic(0.50f, 0.15f, 0.56f, 0.13f, 0.82f, 0.15f, 0.77f, 0.56f),
                    quad(0.50f, 0.15f, 0.54f, 0.09f, 0.61f, 0.13f)
                )),
                DrawingStep(4, "Ujung Rambut & Highlight", "Selesaikan ekor rambut di kiri-kanan dan pola highlight zig-zag.", listOf(
                    quad(0.23f, 0.56f, 0.19f, 0.76f, 0.29f, 0.87f),
                    quad(0.77f, 0.56f, 0.81f, 0.76f, 0.71f, 0.87f),
                    poly(0.36f to 0.34f, 0.43f to 0.31f, 0.49f to 0.34f, 0.56f to 0.31f, 0.64f to 0.34f, colorHex = "#FF5A36")
                ))
            )
        ),

        DrawingTutorial(
            id = "anime_mata",
            title = "Mata Anime",
            category = DrawingCategory.ANIME,
            subtitle = "Kelopak tegas, iris gradasi, dan pantulan cahaya",
            beginnerSteps = listOf(
                DrawingStep(1, "Garis Kelopak Atas", "Buat lengkungan tebal yang sedikit turun di sudut luar mata.", listOf(
                    cubic(0.20f, 0.48f, 0.36f, 0.30f, 0.64f, 0.30f, 0.80f, 0.48f, width = 7f)
                )),
                DrawingStep(2, "Kelopak Bawah & Iris", "Tambahkan garis tipis di bawah dan oval besar untuk iris mata.", listOf(
                    quad(0.28f, 0.66f, 0.50f, 0.71f, 0.72f, 0.65f),
                    oval(0.50f, 0.52f, 0.15f, 0.16f, colorHex = "#3E38D6")
                )),
                DrawingStep(3, "Pupil & Lipatan Kelopak", "Gambar pupil bulat di tengah iris dan garis lipatan tipis di atas mata.", listOf(
                    circle(0.50f, 0.52f, 0.06f),
                    quad(0.27f, 0.32f, 0.50f, 0.24f, 0.73f, 0.33f, width = 3f)
                )),
                DrawingStep(4, "Kilau Cahaya & Alis", "Tambahkan dua lingkaran highlight di iris serta garis alis di atas.", listOf(
                    circle(0.41f, 0.44f, 0.042f, colorHex = "#FF5A36"),
                    circle(0.60f, 0.60f, 0.022f, colorHex = "#FF5A36"),
                    quad(0.20f, 0.22f, 0.50f, 0.15f, 0.82f, 0.24f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Bentuk Bingkai Mata", "Buat sketsa bingkai kelopak atas tebal beserta bulu mata sudut luar.", listOf(
                    cubic(0.18f, 0.49f, 0.35f, 0.29f, 0.66f, 0.29f, 0.82f, 0.49f, width = 7f),
                    line(0.76f, 0.43f, 0.85f, 0.38f, width = 4f),
                    line(0.79f, 0.46f, 0.87f, 0.43f, width = 3.5f)
                )),
                DrawingStep(2, "Iris & Kelopak Bawah", "Gambar garis bawah mata yang halus dan lingkaran iris penuh.", listOf(
                    quad(0.27f, 0.67f, 0.50f, 0.72f, 0.73f, 0.66f),
                    oval(0.50f, 0.52f, 0.155f, 0.165f, colorHex = "#3E38D6")
                )),
                DrawingStep(3, "Pupil, Bayangan Atas & Lipatan", "Tambahkan pupil, lengkung bayangan di setengah atas iris, dan lipatan mata.", listOf(
                    circle(0.50f, 0.53f, 0.06f),
                    quad(0.36f, 0.46f, 0.50f, 0.50f, 0.64f, 0.46f, colorHex = "#3E38D6"),
                    quad(0.26f, 0.31f, 0.50f, 0.23f, 0.74f, 0.32f, width = 3f)
                )),
                DrawingStep(4, "Highlight & Alis Tegas", "Tambahkan pantulan cahaya besar-kecil dan alis berkarakter.", listOf(
                    circle(0.40f, 0.44f, 0.044f, colorHex = "#FF5A36"),
                    circle(0.60f, 0.60f, 0.024f, colorHex = "#FF5A36"),
                    quad(0.18f, 0.21f, 0.49f, 0.14f, 0.83f, 0.24f)
                ))
            )
        ),

        DrawingTutorial(
            id = "anime_ekspresi",
            title = "Ekspresi Anime",
            category = DrawingCategory.ANIME,
            subtitle = "Wajah bahagia dengan mata tersenyum dan tawa lepas",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Kepala", "Gambar kepala anime standar dan garis tengah wajah.", listOf(
                    circle(0.50f, 0.42f, 0.21f, colorHex = "#3E38D6", construction = true),
                    quad(0.29f, 0.44f, 0.31f, 0.66f, 0.50f, 0.75f),
                    quad(0.71f, 0.44f, 0.69f, 0.66f, 0.50f, 0.75f)
                )),
                DrawingStep(2, "Mata Tertawa Melengkung", "Gambar dua lengkungan tajam ke atas untuk mata bahagia.", listOf(
                    quad(0.33f, 0.49f, 0.40f, 0.41f, 0.46f, 0.49f, width = 5.5f),
                    quad(0.54f, 0.49f, 0.60f, 0.41f, 0.67f, 0.49f, width = 5.5f),
                    quad(0.34f, 0.37f, 0.40f, 0.33f, 0.45f, 0.36f),
                    quad(0.55f, 0.36f, 0.60f, 0.33f, 0.66f, 0.37f)
                )),
                DrawingStep(3, "Mulut Tertawa Lebar", "Gambar mulut terbuka berbentuk huruf 'D' miring dengan lidah.", listOf(
                    line(0.42f, 0.59f, 0.58f, 0.59f, colorHex = "#FF5A36"),
                    quad(0.42f, 0.59f, 0.50f, 0.71f, 0.58f, 0.59f, colorHex = "#FF5A36"),
                    quad(0.45f, 0.65f, 0.50f, 0.63f, 0.55f, 0.65f, colorHex = "#FF5A36")
                )),
                DrawingStep(4, "Rona Pipi & Rambut", "Tambahkan garis rona pipi serta rambut pendek ceria.", listOf(
                    line(0.33f, 0.54f, 0.36f, 0.51f, colorHex = "#FF5A36"),
                    line(0.36f, 0.54f, 0.39f, 0.51f, colorHex = "#FF5A36"),
                    line(0.61f, 0.54f, 0.64f, 0.51f, colorHex = "#FF5A36"),
                    line(0.64f, 0.54f, 0.67f, 0.51f, colorHex = "#FF5A36"),
                    poly(0.28f to 0.42f, 0.35f to 0.23f, 0.43f to 0.36f, 0.50f to 0.21f, 0.57f to 0.36f, 0.65f to 0.23f, 0.72f to 0.42f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Kepala & Garis Ekspresi", "Buat bentuk kepala dan garis bantu sedikit mendongak.", listOf(
                    circle(0.50f, 0.42f, 0.21f, colorHex = "#3E38D6", construction = true),
                    quad(0.29f, 0.44f, 0.31f, 0.66f, 0.50f, 0.75f),
                    quad(0.71f, 0.44f, 0.69f, 0.66f, 0.50f, 0.75f)
                )),
                DrawingStep(2, "Mata Tertawa & Alis Naik", "Gambar lengkung mata ekspresif dan alis tinggi.", listOf(
                    quad(0.33f, 0.49f, 0.40f, 0.40f, 0.46f, 0.49f, width = 6f),
                    quad(0.54f, 0.49f, 0.60f, 0.40f, 0.67f, 0.49f, width = 6f),
                    quad(0.33f, 0.35f, 0.40f, 0.31f, 0.45f, 0.34f),
                    quad(0.55f, 0.34f, 0.60f, 0.31f, 0.67f, 0.35f)
                )),
                DrawingStep(3, "Mulut Lebar, Gigi & Rona", "Gambar mulut tertawa, garis gigi atas, dan arsiran rona pipi.", listOf(
                    line(0.41f, 0.58f, 0.59f, 0.58f, colorHex = "#FF5A36"),
                    quad(0.41f, 0.58f, 0.50f, 0.72f, 0.59f, 0.58f, colorHex = "#FF5A36"),
                    line(0.43f, 0.61f, 0.57f, 0.61f),
                    quad(0.45f, 0.66f, 0.50f, 0.64f, 0.55f, 0.66f, colorHex = "#FF5A36"),
                    line(0.33f, 0.54f, 0.36f, 0.51f, colorHex = "#FF5A36"),
                    line(0.36f, 0.54f, 0.39f, 0.51f, colorHex = "#FF5A36"),
                    line(0.61f, 0.54f, 0.64f, 0.51f, colorHex = "#FF5A36"),
                    line(0.64f, 0.54f, 0.67f, 0.51f, colorHex = "#FF5A36")
                )),
                DrawingStep(4, "Rambut & Efek Kilau Bahagia", "Selesaikan rambut dan tambahkan dua bintang kilau kecil di samping wajah.", listOf(
                    poly(0.28f to 0.42f, 0.35f to 0.22f, 0.43f to 0.36f, 0.50f to 0.20f, 0.57f to 0.36f, 0.65f to 0.22f, 0.72f to 0.42f),
                    line(0.80f, 0.28f, 0.80f, 0.36f, colorHex = "#F59E0B"),
                    line(0.76f, 0.32f, 0.84f, 0.32f, colorHex = "#F59E0B")
                ))
            )
        ),

        // ==================== WAJAH MANUSIA ====================
        DrawingTutorial(
            id = "wajah_proporsi",
            title = "Proporsi Wajah",
            category = DrawingCategory.WAJAH_MANUSIA,
            subtitle = "Metode klasik membagi wajah menjadi 3 bagian seimbang",
            beginnerSteps = listOf(
                DrawingStep(1, "Oval Kepala", "Gambar oval proporsional dengan bagian atas sedikit lebih lebar daripada dagu.", listOf(
                    oval(0.50f, 0.48f, 0.22f, 0.29f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Garis Tengah & Sepertiga", "Bagi wajah secara vertikal dan buat garis mata di tengah, hidung, serta mulut.", listOf(
                    line(0.50f, 0.19f, 0.50f, 0.77f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.28f, 0.48f, 0.72f, 0.48f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.34f, 0.60f, 0.66f, 0.60f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.39f, 0.68f, 0.61f, 0.68f, colorHex = "#3E38D6", width = 2.5f, construction = true)
                )),
                DrawingStep(3, "Alis & Mata Seimbang", "Jarak antar dua mata selebar satu mata. Gambar alis dan mata di garis tengah.", listOf(
                    oval(0.39f, 0.48f, 0.052f, 0.025f),
                    circle(0.39f, 0.48f, 0.018f),
                    quad(0.33f, 0.42f, 0.39f, 0.40f, 0.46f, 0.42f),
                    oval(0.61f, 0.48f, 0.052f, 0.025f),
                    circle(0.61f, 0.48f, 0.018f),
                    quad(0.54f, 0.42f, 0.61f, 0.40f, 0.67f, 0.42f)
                )),
                DrawingStep(4, "Hidung, Mulut & Telinga", "Gambar hidung di garis kedua, bibir di garis ketiga, dan telinga sejajar mata-hidung.", listOf(
                    quad(0.46f, 0.59f, 0.50f, 0.61f, 0.54f, 0.59f),
                    quad(0.43f, 0.68f, 0.50f, 0.67f, 0.57f, 0.68f, colorHex = "#FF5A36"),
                    quad(0.45f, 0.70f, 0.50f, 0.72f, 0.55f, 0.70f, colorHex = "#FF5A36"),
                    quad(0.28f, 0.46f, 0.24f, 0.53f, 0.29f, 0.60f),
                    quad(0.72f, 0.46f, 0.76f, 0.53f, 0.71f, 0.60f)
                )),
                DrawingStep(5, "Garis Rambut & Leher", "Tambahkan garis batas rambut di dahi dan leher di bawah rahang.", listOf(
                    quad(0.30f, 0.35f, 0.50f, 0.25f, 0.70f, 0.35f),
                    line(0.40f, 0.73f, 0.39f, 0.89f),
                    line(0.60f, 0.73f, 0.61f, 0.89f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Lingkaran Cranium & Rahang", "Gunakan metode Loomis: lingkaran atas lalu potong sisi pelipis dan tarik rahang.", listOf(
                    circle(0.50f, 0.40f, 0.21f, colorHex = "#3E38D6", construction = true),
                    quad(0.30f, 0.42f, 0.32f, 0.66f, 0.50f, 0.77f),
                    quad(0.70f, 0.42f, 0.68f, 0.66f, 0.50f, 0.77f)
                )),
                DrawingStep(2, "Grid Proporsi Loomis", "Gambar garis rambut, garis alis, garis mata, pangkal hidung, dan garis mulut.", listOf(
                    line(0.50f, 0.18f, 0.50f, 0.77f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.32f, 0.31f, 0.68f, 0.31f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.29f, 0.43f, 0.71f, 0.43f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.29f, 0.48f, 0.71f, 0.48f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.34f, 0.60f, 0.66f, 0.60f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    line(0.38f, 0.68f, 0.62f, 0.68f, colorHex = "#3E38D6", width = 2.5f, construction = true)
                )),
                DrawingStep(3, "Mata & Alis Proporsional", "Gambar kelopak mata atas-bawah, iris, dan alis mengikuti lebar tulang pipi.", listOf(
                    oval(0.39f, 0.48f, 0.052f, 0.024f),
                    circle(0.39f, 0.48f, 0.017f),
                    quad(0.33f, 0.43f, 0.39f, 0.40f, 0.46f, 0.43f),
                    oval(0.61f, 0.48f, 0.052f, 0.024f),
                    circle(0.61f, 0.48f, 0.017f),
                    quad(0.54f, 0.43f, 0.61f, 0.40f, 0.67f, 0.43f)
                )),
                DrawingStep(4, "Hidung, Bibir & Telinga", "Detailkan batang hidung, cuping hidung, lekuk bibir atas-bawah, dan telinga.", listOf(
                    line(0.47f, 0.48f, 0.47f, 0.58f, colorHex = "#3E38D6", width = 2.5f),
                    quad(0.45f, 0.59f, 0.50f, 0.61f, 0.55f, 0.59f),
                    quad(0.43f, 0.68f, 0.47f, 0.66f, 0.50f, 0.675f, colorHex = "#FF5A36"),
                    quad(0.50f, 0.675f, 0.53f, 0.66f, 0.57f, 0.68f, colorHex = "#FF5A36"),
                    quad(0.45f, 0.70f, 0.50f, 0.725f, 0.55f, 0.70f, colorHex = "#FF5A36"),
                    quad(0.29f, 0.44f, 0.24f, 0.52f, 0.30f, 0.60f),
                    quad(0.71f, 0.44f, 0.76f, 0.52f, 0.70f, 0.60f)
                )),
                DrawingStep(5, "Rambut, Leher & Bahu", "Tambahkan garis rambut, leher dengan otot ringan, dan bahu.", listOf(
                    quad(0.29f, 0.39f, 0.32f, 0.22f, 0.50f, 0.22f),
                    quad(0.50f, 0.22f, 0.68f, 0.22f, 0.71f, 0.39f),
                    line(0.40f, 0.72f, 0.38f, 0.89f),
                    line(0.60f, 0.72f, 0.62f, 0.89f),
                    quad(0.24f, 0.90f, 0.38f, 0.86f, 0.50f, 0.91f),
                    quad(0.50f, 0.91f, 0.62f, 0.86f, 0.76f, 0.90f)
                ))
            )
        ),

        DrawingTutorial(
            id = "wajah_mata",
            title = "Mata Manusia",
            category = DrawingCategory.WAJAH_MANUSIA,
            subtitle = "Anatomi kelopak, kelenjar air mata, iris, dan bulu mata",
            beginnerSteps = listOf(
                DrawingStep(1, "Bentuk Almond", "Gambar lengkungan kelopak atas dan bawah bertemu di sudut mata.", listOf(
                    quad(0.20f, 0.52f, 0.50f, 0.32f, 0.80f, 0.50f),
                    quad(0.20f, 0.52f, 0.50f, 0.68f, 0.80f, 0.50f)
                )),
                DrawingStep(2, "Iris & Pupil", "Gambar lingkaran iris yang sebagian tertutup kelopak atas dan pupil di tengah.", listOf(
                    circle(0.50f, 0.50f, 0.125f, colorHex = "#3E38D6"),
                    circle(0.50f, 0.50f, 0.055f)
                )),
                DrawingStep(3, "Lipatan Kelopak & Alis", "Tambahkan lipatan kelopak atas dan bentuk alis alami.", listOf(
                    quad(0.24f, 0.38f, 0.50f, 0.26f, 0.78f, 0.39f),
                    quad(0.18f, 0.24f, 0.48f, 0.16f, 0.82f, 0.26f)
                )),
                DrawingStep(4, "Bulu Mata & Kilau", "Beri helai bulu mata pendek melengkung dan titik cahaya di iris.", listOf(
                    circle(0.45f, 0.45f, 0.025f, colorHex = "#FF5A36"),
                    line(0.32f, 0.43f, 0.29f, 0.38f),
                    line(0.45f, 0.40f, 0.46f, 0.34f),
                    line(0.60f, 0.41f, 0.63f, 0.35f),
                    line(0.72f, 0.45f, 0.77f, 0.40f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Poros Mata & Sudut", "Buat garis sumbu miring ringan dan gambar kontur almond serta saluran air mata.", listOf(
                    line(0.16f, 0.52f, 0.84f, 0.49f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    quad(0.20f, 0.52f, 0.50f, 0.31f, 0.80f, 0.50f),
                    quad(0.20f, 0.52f, 0.50f, 0.69f, 0.80f, 0.50f),
                    quad(0.20f, 0.52f, 0.24f, 0.53f, 0.26f, 0.50f)
                )),
                DrawingStep(2, "Iris, Pupil & Serat Iris", "Gambar iris, pupil, dan beberapa garis radial halus di dalam iris.", listOf(
                    circle(0.50f, 0.50f, 0.13f, colorHex = "#3E38D6"),
                    circle(0.50f, 0.50f, 0.055f),
                    line(0.40f, 0.44f, 0.45f, 0.47f, colorHex = "#3E38D6"),
                    line(0.60f, 0.44f, 0.55f, 0.47f, colorHex = "#3E38D6"),
                    line(0.42f, 0.57f, 0.46f, 0.54f, colorHex = "#3E38D6"),
                    line(0.58f, 0.57f, 0.54f, 0.54f, colorHex = "#3E38D6")
                )),
                DrawingStep(3, "Lipatan Kelopak & Garis Air", "Tambahkan garis kelopak bawah (waterline) serta lipatan atas yang dalam.", listOf(
                    quad(0.26f, 0.60f, 0.50f, 0.65f, 0.74f, 0.58f, width = 2.5f),
                    quad(0.23f, 0.37f, 0.50f, 0.25f, 0.79f, 0.38f)
                )),
                DrawingStep(4, "Alis Bertekstur & Bulu Mata", "Gambar helaian bulu mata atas-bawah, alis, dan pantulan cahaya.", listOf(
                    circle(0.45f, 0.45f, 0.026f, colorHex = "#FF5A36"),
                    quad(0.18f, 0.24f, 0.48f, 0.16f, 0.83f, 0.26f),
                    line(0.32f, 0.42f, 0.28f, 0.37f),
                    line(0.44f, 0.39f, 0.44f, 0.33f),
                    line(0.58f, 0.40f, 0.61f, 0.34f),
                    line(0.71f, 0.44f, 0.77f, 0.39f)
                ))
            )
        ),

        DrawingTutorial(
            id = "wajah_hidung",
            title = "Hidung Proporsional",
            category = DrawingCategory.WAJAH_MANUSIA,
            subtitle = "Membentuk ujung hidung dan cuping dari 3 lingkaran bantu",
            beginnerSteps = listOf(
                DrawingStep(1, "Tiga Lingkaran Bantu", "Gambar satu lingkaran di tengah dan dua lingkaran lebih kecil di sampingnya.", listOf(
                    circle(0.50f, 0.62f, 0.10f, colorHex = "#3E38D6", construction = true),
                    circle(0.37f, 0.66f, 0.06f, colorHex = "#3E38D6", construction = true),
                    circle(0.63f, 0.66f, 0.06f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Batang & Ujung Hidung", "Tarik garis batang hidung dari atas dan pertegas lengkung ujung bawah.", listOf(
                    line(0.44f, 0.26f, 0.43f, 0.56f),
                    line(0.56f, 0.26f, 0.57f, 0.56f),
                    quad(0.42f, 0.68f, 0.50f, 0.74f, 0.58f, 0.68f)
                )),
                DrawingStep(3, "Cuping & Lubang Hidung", "Gambar sayap hidung kiri-kanan dan lubang hidung melengkung.", listOf(
                    quad(0.37f, 0.59f, 0.29f, 0.65f, 0.35f, 0.71f),
                    quad(0.63f, 0.59f, 0.71f, 0.65f, 0.65f, 0.71f),
                    quad(0.36f, 0.70f, 0.41f, 0.66f, 0.44f, 0.70f, width = 5.5f),
                    quad(0.56f, 0.70f, 0.59f, 0.66f, 0.64f, 0.70f, width = 5.5f)
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Konstruksi Sumbu & Bola Hidung", "Buat sumbu vertikal serta 3 lingkaran proporsi ujung dan cuping.", listOf(
                    line(0.50f, 0.20f, 0.50f, 0.78f, colorHex = "#3E38D6", width = 2.5f, construction = true),
                    circle(0.50f, 0.62f, 0.10f, colorHex = "#3E38D6", construction = true),
                    circle(0.36f, 0.66f, 0.06f, colorHex = "#3E38D6", construction = true),
                    circle(0.64f, 0.66f, 0.06f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Pangkal Alis & Batang Hidung", "Hubungkan pangkal batang hidung menuju lengkung tulang alis.", listOf(
                    quad(0.38f, 0.23f, 0.45f, 0.34f, 0.43f, 0.56f),
                    quad(0.62f, 0.23f, 0.55f, 0.34f, 0.57f, 0.56f)
                )),
                DrawingStep(3, "Ujung, Cuping & Lubang", "Pertegas ujung hidung, cuping kiri-kanan, dan bentuk lubang hidung.", listOf(
                    quad(0.42f, 0.68f, 0.50f, 0.74f, 0.58f, 0.68f),
                    quad(0.36f, 0.59f, 0.28f, 0.66f, 0.35f, 0.71f),
                    quad(0.64f, 0.59f, 0.72f, 0.66f, 0.65f, 0.71f),
                    quad(0.36f, 0.70f, 0.41f, 0.66f, 0.44f, 0.70f, width = 5.5f),
                    quad(0.56f, 0.70f, 0.59f, 0.66f, 0.64f, 0.70f, width = 5.5f)
                )),
                DrawingStep(4, "Bayangan & Filtrum", "Tambahkan garis bayangan halus di satu sisi dan lekuk atas bibir.", listOf(
                    line(0.55f, 0.38f, 0.56f, 0.54f, colorHex = "#FF5A36"),
                    quad(0.47f, 0.74f, 0.50f, 0.80f, 0.53f, 0.74f, colorHex = "#FF5A36")
                ))
            )
        ),

        DrawingTutorial(
            id = "wajah_mulut",
            title = "Mulut & Bibir",
            category = DrawingCategory.WAJAH_MANUSIA,
            subtitle = "Membentuk busur cupid bibir atas dan volume bibir bawah",
            beginnerSteps = listOf(
                DrawingStep(1, "Garis Tengah Mulut", "Gambar garis mendatar sedikit melengkung sebagai pertemuan kedua bibir.", listOf(
                    quad(0.22f, 0.50f, 0.50f, 0.53f, 0.78f, 0.50f)
                )),
                DrawingStep(2, "Busur Cupid Bibir Atas", "Buat lekukan huruf 'M' lembut di atas tengah lalu turun ke sudut mulut.", listOf(
                    quad(0.22f, 0.50f, 0.38f, 0.38f, 0.45f, 0.41f, colorHex = "#FF5A36"),
                    quad(0.45f, 0.41f, 0.50f, 0.44f, 0.55f, 0.41f, colorHex = "#FF5A36"),
                    quad(0.55f, 0.41f, 0.62f, 0.38f, 0.78f, 0.50f, colorHex = "#FF5A36")
                )),
                DrawingStep(3, "Volume Bibir Bawah", "Tambahkan lengkungan penuh di bawah untuk membentuk bibir bawah.", listOf(
                    quad(0.28f, 0.53f, 0.50f, 0.69f, 0.72f, 0.53f, colorHex = "#FF5A36")
                ))
            ),
            intermediateSteps = listOf(
                DrawingStep(1, "Tiga Lingkaran Volume", "Buat dua lingkaran di bibir bawah dan satu titik atas untuk struktur.", listOf(
                    circle(0.50f, 0.46f, 0.055f, colorHex = "#3E38D6", construction = true),
                    circle(0.42f, 0.56f, 0.07f, colorHex = "#3E38D6", construction = true),
                    circle(0.58f, 0.56f, 0.07f, colorHex = "#3E38D6", construction = true)
                )),
                DrawingStep(2, "Garis Pemisah Bibir", "Tarik garis pemisah bibir dengan lekuk kecil di tengah dan sudut gelap.", listOf(
                    quad(0.20f, 0.50f, 0.36f, 0.48f, 0.50f, 0.52f),
                    quad(0.50f, 0.52f, 0.64f, 0.48f, 0.80f, 0.50f)
                )),
                DrawingStep(3, "Kontur Bibir Atas & Bawah", "Gambar busur cupid bibir atas dan kontur penuh bibir bawah.", listOf(
                    quad(0.20f, 0.50f, 0.37f, 0.37f, 0.45f, 0.40f, colorHex = "#FF5A36"),
                    quad(0.45f, 0.40f, 0.50f, 0.43f, 0.55f, 0.40f, colorHex = "#FF5A36"),
                    quad(0.55f, 0.40f, 0.63f, 0.37f, 0.80f, 0.50f, colorHex = "#FF5A36"),
                    quad(0.26f, 0.53f, 0.50f, 0.70f, 0.74f, 0.53f, colorHex = "#FF5A36")
                )),
                DrawingStep(4, "Tekstur & Bayangan Dagu", "Tambahkan garis tekstur ringan bibir bawah dan lengkung bayangan dagu.", listOf(
                    line(0.44f, 0.56f, 0.43f, 0.62f, colorHex = "#FF5A36"),
                    line(0.56f, 0.56f, 0.57f, 0.62f, colorHex = "#FF5A36"),
                    quad(0.42f, 0.74f, 0.50f, 0.77f, 0.58f, 0.74f)
                ))
            )
        )
    )
}
