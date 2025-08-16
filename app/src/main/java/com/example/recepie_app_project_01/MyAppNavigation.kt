package com.example.recepie_app_project_01

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recepie_app_project_01.pages.AccountPage
import com.example.recepie_app_project_01.pages.BlogPage
import com.example.recepie_app_project_01.pages.BottomNavigationBar
import com.example.recepie_app_project_01.pages.HomePage

import com.example.recepie_app_project_01.pages.LoginPage
import com.example.recepie_app_project_01.pages.MealPlanner
import com.example.recepie_app_project_01.pages.RecipeDetailPage
import com.example.recepie_app_project_01.pages.SearchPageResult
import com.example.recepie_app_project_01.pages.SignUpPage
import com.example.recepie_app_project_01.pages.Customize_meal_plan
import com.example.recepie_app_project_01.pages.Generate_meal_plan
import com.example.recepie_app_project_01.pages.IngredientPage

@Composable
fun MyAppNavigation(modifier: Modifier = Modifier, authViewModel: AuthViewModel) {
    val navController = rememberNavController()
    val currentBackStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = currentBackStackEntry?.destination?.route
    val bottomBarRoutes = listOf("login","signup")
    val showBottomBar = currentRoute in bottomBarRoutes
    Scaffold (
        bottomBar= {
            if (!showBottomBar) {
                BottomNavigationBar(navController = navController)
            }
        }
    ){  innerPadding ->
        NavHost(navController=navController,
            startDestination = "login",
            modifier = Modifier.padding(innerPadding)
            ) {

            composable("login") {
                LoginPage(modifier, navController, authViewModel)
            }
            composable("signup") {
                SignUpPage(modifier, navController, authViewModel)
            }
            composable("home") {
                HomePage(modifier, navController, authViewModel)
            }
            composable("mealPlanner"){
                MealPlanner(navController)
            }
            composable("generate_meal_plan"){
                Generate_meal_plan()
            }
            composable("customize_meal_plan"){
                Customize_meal_plan()
            }
            composable(route = "recipe_detail/{recipeId}",
                arguments = listOf(navArgument("recipeId") {
                    type = NavType.IntType
                })
            ) { backStateEntry ->
                val recipeId = backStateEntry.arguments?.getInt("recipeId") ?: 0
                RecipeDetailPage(recipeId = recipeId, navController = navController)
            }
            composable("account") {
                AccountPage()
            }
            composable("blogs") {
                BlogPage()
            }
            composable("ingredients"){
                IngredientPage()
            }
            composable(
                route = "search_results/{query}",
                arguments = listOf(navArgument("query") {
                    type = NavType.StringType
                    defaultValue = ""
                })
            ) { backStateEntry ->
                val query = backStateEntry.arguments?.getString("query") ?: ""
                SearchPageResult(query = query, navController = navController)
            }
        }}}

