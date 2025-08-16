package com.example.recepie_app_project_01.viewmodel

import androidx.lifecycle.ViewModel
import com.example.recepie_app_project_01.model.MealPlanItem
import com.example.recepie_app_project_01.model.MealPlanRepository

class MealPlannerViewModel : ViewModel() {
    private val repository = MealPlanRepository()

    fun addMeal(item: MealPlanItem, onSuccess: () -> Unit, onFailure: (Throwable) -> Unit) {
        repository.addMeal(item, onSuccess, onFailure)
    }
}