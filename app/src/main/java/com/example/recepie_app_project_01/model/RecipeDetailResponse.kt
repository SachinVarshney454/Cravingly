package com.example.recepie_app_project_01.model

import android.health.connect.AggregateRecordsResponse

data class RecipeDetailResponse (
    val id: Int,
    val image: String,
    val title: String,
    val servings: Int,
    val readyInMinutes: Int,
    val aggregateLikes : Int,
    val extendedIngredients: List<Ingredient>,
    val instructions: String?,
    val nutrition: Nutrition?
)
data class Ingredient(
    val name: String,
    val amount : Double,
    val unit: String
)
data class Nutrition(
    val nutrients: List<Nutrient>
)
data class Nutrient(
    val name: String,
    val amount: Double,
    val unit: String
)