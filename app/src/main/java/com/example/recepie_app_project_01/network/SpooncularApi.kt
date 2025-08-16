package com.example.recepie_app_project_01.network

import com.example.recepie_app_project_01.model.FactResponse
import com.example.recepie_app_project_01.model.Ingredient
import com.example.recepie_app_project_01.model.JokeResponse
import com.example.recepie_app_project_01.model.MealPlanResponse
import com.example.recepie_app_project_01.model.Recipe
import com.example.recepie_app_project_01.model.RecipeDetailResponse
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.recepie_app_project_01.model.RecipeSearchResponse
import com.example.recepie_app_project_01.model.SuggestionResponse
import retrofit2.http.Path

val apikey1="d05c8f06f04041198fd589fd03da095a"

val apikey2="0b243814a1e14620b03f42a38a3222b7"
interface SpooncularApi {
    @GET("recipes/complexSearch")
    suspend fun searchRecipes(
        @Query("query") query: String,
        @Query("apiKey") apiKey: String = apikey1
    ): RecipeSearchResponse


    @GET("recipes/{id}/information")
    suspend fun getRecipeInformation(
        @Path("id") id: Int,
        @Query("includeNutrition") includeNutrition: Boolean = true,
        @Query("apiKey") apiKey: String = apikey1
    ): RecipeDetailResponse

    @GET("recipes/autocomplete")
    suspend fun getRecipeSuggestions(
        @Query("query") query: String,
        @Query("number") number: Int=8,
        @Query("apiKey") apiKey: String = apikey1
    ): List<SuggestionResponse>

    @GET("recipes/random")
    suspend fun getRandomRecipes(
        @Query("number") number: Int=1,
        @Query("apiKey") apiKey: String = apikey1
    ): RecipeSearchResponse


    @GET("food/jokes/random")
    suspend fun getJokes(
        @Query("apiKey") apiKey: String= apikey1
    ) : JokeResponse

    @GET("food/trivia/random")
    suspend fun getFact(
        @Query("apiKey") apiKey: String= apikey1
    ): FactResponse

    @GET("mealplanner/generate")
    suspend fun generateMealPlan(
        @Query("apiKey") apiKey: String= apikey1,
        @Query("timeFrame") timeFrame: String,
        @Query("diet") diet:String?,
        @Query("targetCalories") targetCalories: Int?,
        @Query("exclude") exclude: String?
    ): MealPlanResponse

}

