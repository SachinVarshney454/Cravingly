package com.example.recepie_app_project_01.model

data class MealPlanRequest (
    val timeFrame: String="week",
    val diet: String?=null,
    val targetCalories: Int?= null,
    val exclude: String? = null
)