package com.example.recepie_app_project_01.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.recepie_app_project_01.model.Meal
import com.example.recepie_app_project_01.model.MealPlanRepository
import com.example.recepie_app_project_01.model.MealPlanResponse
import com.example.recepie_app_project_01.model.Recipe
import com.example.recepie_app_project_01.model.RecipeSearchResponse
import com.example.recepie_app_project_01.model.SuggestionResponse
import com.example.recepie_app_project_01.network.RetrofitInstance
import com.google.firebase.firestore.Exclude
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException


class HomeViewModel : ViewModel(){
    private val _recipes= MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage
    private val _suggestions= MutableStateFlow<List<SuggestionResponse>>(emptyList())
    val suggestions: StateFlow<List<SuggestionResponse>> = _suggestions

    fun searchRecipes(query:String){
        viewModelScope.launch {
            try{
                val response: RecipeSearchResponse =
                    RetrofitInstance.api.searchRecipes(query)
                _recipes.value = response.results
            } catch(e: Exception){
                _recipes.value = emptyList()
                _errorMessage.value = "Failed to load recipes: ${e.localizedMessage ?: "Unknown error"}"
            }
        }
    }

    fun fetchSuggestions(query: String){
        viewModelScope.launch {
            try{

                val result=RetrofitInstance.api.getRecipeSuggestions(query)
                _suggestions.value = result

            }catch (e:Exception){
                _suggestions.value= emptyList()
            }
        }
    }
    fun clearSuggestions() {
        _suggestions.value = emptyList()
    }

    fun fetchRandomrecipe(){
        viewModelScope.launch {
            try{
                val response=RetrofitInstance.api.getRandomRecipes(number = 1)
                _recipes.value=response.recipes
            }catch (e:Exception){
                _recipes.value = emptyList()
                _errorMessage.value = "Failed to load recipes: ${e.localizedMessage ?: "Unknown error"}"
            }
            }
        }



    private val _joke=MutableStateFlow<String?>(null)
    val joke: StateFlow<String?> = _joke
    private val _fact=MutableStateFlow<String?>(null)
    val fact:  StateFlow<String?> = _fact
    private val _isLoadingJoke = MutableStateFlow(false)
    val isLoadingJoke: StateFlow<Boolean> = _isLoadingJoke

    private val _isLoadingFact = MutableStateFlow(false)
    val isLoadingFact: StateFlow<Boolean> = _isLoadingFact
    fun clearFact(){
        _fact.value=null
    }

    fun clearJoke(){
        _joke.value=null
    }
    fun fetchJokes(){
        viewModelScope.launch {
            _isLoadingJoke.value=true
            clearFact()
            _joke.value=null
            try{
                val response= RetrofitInstance.api.getJokes()
                _joke.value= response.text


            }catch (e:Exception){
                _joke.value="Failed to fetch joke: ${e.localizedMessage}"
            }
            _isLoadingJoke.value=false
        }
    }
    fun fetchFacts(){
        viewModelScope.launch {
            _isLoadingFact.value=true
            clearJoke()
            _fact.value=null
            try{
                val response=RetrofitInstance.api.getFact()
                _fact.value=response.text


            }catch (e:Exception){
                _fact.value="Failed to fetch facts: ${e.localizedMessage}"
            }
            _isLoadingFact.value=false
        }
    }

    private  val repo=MealPlanRepository()
    var generatedMealPlan= mutableStateOf<MealPlanResponse?>(null)
        private set
    val userMeals= mutableStateListOf<Meal>()

    fun generateMealPlan(diet:String?, calories: Int?,exclude: String?){
        viewModelScope.launch {
            try{
                val response=RetrofitInstance.api.generateMealPlan(
                    apiKey = "0b243814a1e14620b03f42a38a3222b7",
                    timeFrame = "week",
                    diet=diet,
                    targetCalories = calories,
                    exclude=exclude
                )
                generatedMealPlan.value=response
                repo.saveGeneratedMealPlan(response, onSuccess = {}, onFailure = {})

            }catch (e:Exception){
                Log.e("MealPlan", "Failed to fetch meal plan", e)
            }
        }
    }
    fun loadSaveMealPlan() {
        repo.loadGeneratedMealPlan { plan ->
            if (plan != null) {
                generatedMealPlan.value = plan
            } else {
                Log.d("MealPlan", "No saved meal plan found")
            }
        }
    }

    fun fetchUserMeals(){
        repo.getMeals {
            meals->
            userMeals.clear()
            userMeals.addAll(meals)
        }
    }
    fun updateMeal(meal: Meal) {
        repo.updateMeal(meal,
            onSuccess = { fetchUserMeals() },
            onFailure = { Log.e("HomeViewModel", "Failed to update meal", it) }
        )
    }

    fun deleteMeal(mealId: String) {
        repo.deleteMeal(mealId,
            onSuccess = { fetchUserMeals() },
            onFailure = { Log.e("HomeViewModel", "Failed to delete meal", it) }
        )
    }

    fun addMeal(meal: Meal) {
        repo.addMeal(meal,
            onSuccess = { fetchUserMeals() },
            onFailure = { Log.e("HomeViewModel", "Failed to add meal", it) }
        )
    }





    }

