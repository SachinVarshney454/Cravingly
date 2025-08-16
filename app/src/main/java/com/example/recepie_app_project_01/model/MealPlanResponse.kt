package com.example.recepie_app_project_01.model

import androidx.annotation.Keep
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.gson.annotations.SerializedName

@Keep
@IgnoreExtraProperties
data class MealPlanResponse(
    val week: Week? = null,
    val nutrients: Nutrients? = null
) {
    @Keep
    @IgnoreExtraProperties
    data class Week(
        val monday: Day? = null,
        val tuesday: Day? = null,
        val wednesday: Day? = null,
        val thursday: Day? = null,
        val friday: Day? = null,
        val saturday: Day? = null,
        val sunday: Day? = null
    )

    @Keep
    @IgnoreExtraProperties
    data class Day(
        val meals: List<MealItem> = emptyList(),
        val nutrients: Nutrients? = null
    )

    @Keep
    @IgnoreExtraProperties
    data class MealItem(
        val id: Int = 0,
        val title: String = "",
        val readyInMinutes: Int = 0,
        val servings: Int = 0,
        val sourceUrl: String? = null,
        val image: String? = null
    )

    @Keep
    @IgnoreExtraProperties
    data class Nutrients(
        val calories: Double = 0.0,
        val protein: Double = 0.0,
        val fat: Double = 0.0,
        val carbohydrates: Double = 0.0
    )
}