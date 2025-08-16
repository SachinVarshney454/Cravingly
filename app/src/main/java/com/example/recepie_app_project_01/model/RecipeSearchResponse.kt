package com.example.recepie_app_project_01.model

import androidx.compose.ui.geometry.Offset

data class RecipeSearchResponse (
    val results : List<Recipe>,
    val offset: Int,
    val number: Int,
    val totalResults: Int,
    val recipes: List<Recipe>
)

data class Recipe(
    val id: Int,
    val title: String,
    val image: String,
    val imageType: String
)
