package com.example.recepie_app_project_01.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recepie_app_project_01.model.RecipeDetailResponse
import com.example.recepie_app_project_01.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class RecipeDetailViewModel: ViewModel(){
    private val _recipeDetail =MutableStateFlow<RecipeDetailResponse?>(null)
    val recipeDetail: StateFlow<RecipeDetailResponse?> =_recipeDetail
    fun loadRecipeDetail(id:Int){
        viewModelScope.launch{
            try{
                val response =RetrofitInstance.api.getRecipeInformation(id)
                _recipeDetail.value=response
            }catch (e: Exception){
                _recipeDetail.value=null
            }
        }
    }
}