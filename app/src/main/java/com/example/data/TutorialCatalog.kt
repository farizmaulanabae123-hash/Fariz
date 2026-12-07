package com.example.data

import com.example.model.DrawingCategory
import com.example.model.DrawingTutorial

object TutorialCatalog {
    val builtInTutorials: List<DrawingTutorial> by lazy {
        AnimalsAndFruitsCatalog.tutorials + ScenesCartoonAnimeHumanCatalog.tutorials
    }

    fun findBuiltIn(id: String): DrawingTutorial? =
        builtInTutorials.firstOrNull { it.id == id }

    val browseCategories: List<DrawingCategory> = listOf(
        DrawingCategory.HEWAN,
        DrawingCategory.BUAH,
        DrawingCategory.PEMANDANGAN,
        DrawingCategory.KARTUN,
        DrawingCategory.ANIME,
        DrawingCategory.WAJAH_MANUSIA
    )
}
