package com.example.recepie_app_project_01.pages

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.recepie_app_project_01.model.Meal
import com.example.recepie_app_project_01.model.MealPlanResponse
import com.example.recepie_app_project_01.viewmodel.HomeViewModel

@Composable
fun MealPlanner(navController: NavHostController){
    Text("this is meal")
    Column{
        Button(
            onClick = {
                navController.navigate("generate_meal_plan")
            }
        ) {Text("Generate meal plan") }
        Button(
            onClick = {
                navController.navigate("customize_meal_plan")
            }
        ){Text("Customize meal plan")}
    }
}
@Composable
fun Generate_meal_plan(viewModel: HomeViewModel = viewModel()) {
    val mealPlan = viewModel.generatedMealPlan.value
    var calories by remember { mutableStateOf("") }
    var diet by remember { mutableStateOf("") }
    var exclude by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        try {
            viewModel.loadSaveMealPlan()
        } catch (e: Exception) {
            Log.e("MealPlan", "Crash loading saved plan: ${e.message}", e)
        }
    }

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        item {
            Text("Enter your preferences")
            OutlinedTextField(
                value = calories,
                onValueChange = { calories = it },
                label = { Text("Target calories") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = diet,
                onValueChange = { diet = it },
                label = { Text("Diet(eg veg, nonveg, vegan") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = exclude,
                onValueChange = { exclude = it },
                label = { Text("Exclude Ingredients ( comma-separated") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Button(onClick = {
                val caloriesInt = calories.toIntOrNull()
                viewModel.generateMealPlan(
                    diet = diet.takeIf { it.isNotBlank() },
                    calories = caloriesInt,
                    exclude = exclude.takeIf { it.isNotBlank() })
            }) {
                Text("Generate Plan")
            }

            Text("Generated Meal Plan")
            if (mealPlan?.week == null) {
                Text("No plan yet")
            } else {
                val days = listOf(
                    "Monday" to mealPlan.week.monday,
                    "Tuesday" to mealPlan.week.tuesday,
                    "Wednesday" to mealPlan.week.wednesday,
                    "Thursday" to mealPlan.week.thursday,
                    "Friday" to mealPlan.week.friday,
                    "Saturday" to mealPlan.week.saturday,
                    "Sunday" to mealPlan.week.sunday
                )

                days.forEach { (dayName, dayData) ->
                    if (dayData != null && dayData.meals.isNotEmpty()) {
                        Text(text = dayName, style = MaterialTheme.typography.titleMedium)
                        dayData.meals.forEach { meal ->
                            Text("- ${meal.title}")
                        }
                    } else {
                        Text(text = "$dayName: No meals found", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}



@Composable
fun Customize_meal_plan(viewModel: HomeViewModel = viewModel()) {
        val meals = viewModel.userMeals
        var title by remember { mutableStateOf("") }
        var day by remember { mutableStateOf("") }
        var mealType by remember { mutableStateOf("") }
        var editingMeal by remember { mutableStateOf<Meal?>(null) }

        LaunchedEffect(Unit) {
            viewModel.fetchUserMeals()
        }

        Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)) {

            Text(
                text = if (editingMeal == null) "Add Meal" else "Edit Meal",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Meal Title") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = day,
                onValueChange = { day = it },
                label = { Text("Day (e.g., Monday)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = mealType,
                onValueChange = { mealType = it },
                label = { Text("Meal Type (e.g., Breakfast)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (title.isNotBlank() && day.isNotBlank() && mealType.isNotBlank()) {
                        val meal = Meal(
                            id = editingMeal?.id ?: "",
                            title = title,
                            day = day,
                            mealType = mealType
                        )
                        if (editingMeal == null) {
                            viewModel.addMeal(meal)
                        } else {
                            viewModel.updateMeal(meal)
                            editingMeal = null
                        }
                        title = ""
                        day = ""
                        mealType = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (editingMeal == null) "Add Meal" else "Update Meal")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Your Custom Meal Plan", style = MaterialTheme.typography.titleMedium)

            if (meals.isEmpty()) {
                Text("No meals yet.")
            } else {
                meals.forEach { meal ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("${meal.day} - ${meal.mealType}", style = MaterialTheme.typography.bodyMedium)
                                Text(meal.title, style = MaterialTheme.typography.bodyLarge)
                            }
                            Row {
                                IconButton(onClick = {
                                    title = meal.title
                                    day = meal.day
                                    mealType = meal.mealType
                                    editingMeal = meal
                                }) {
                                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                                }
                                IconButton(onClick = {
                                    viewModel.deleteMeal(meal.id)
                                }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
