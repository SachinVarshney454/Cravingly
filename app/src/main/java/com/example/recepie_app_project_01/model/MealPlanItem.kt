package com.example.recepie_app_project_01.model

data class MealPlanItem (
    val id: String="",
    val userId: String="",
    val recipeId: Int=0,
    val recipeTitle: String="",
    val recipeImage: String="",
    val day:String="",
    val mealType: String=""
)