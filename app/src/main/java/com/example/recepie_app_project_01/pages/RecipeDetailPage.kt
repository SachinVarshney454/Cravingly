package com.example.recepie_app_project_01.pages

import android.annotation.SuppressLint
import android.net.wifi.SoftApConfiguration
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background

import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController

import coil.compose.AsyncImage
import com.example.recepie_app_project_01.model.MealPlanItem
import com.example.recepie_app_project_01.model.Recipe
import com.example.recepie_app_project_01.viewmodel.RecipeDetailViewModel

//
//@Composable
//fun RecipeDetailPage(recipeId: Int,navController : NavHostController,viewModel: RecipeDetailViewModel= viewModel()){
//    val recipe by viewModel.recipeDetail.collectAsState()
//    LaunchedEffect(Unit) {
//        viewModel.loadRecipeDetail(recipeId)
//
//    }
//    recipe?.let {
//        LazyColumn(modifier = Modifier.padding(16.dp)) {
//            item {
//                Button(onClick = { navController.popBackStack() }) {
//                    Text("Back")
//                }
//
//                Spacer(modifier = Modifier.height(16.dp))
//                Text(text = it.title, fontSize = 24.sp)
//                AsyncImage(model = it.image, contentDescription = null)
//                Text(text = "Ready In ${it.readyInMinutes} mins")
//                Text(text = "Servings ${it.servings}")
//                Text(text = "Likes ${it.aggregateLikes}")
//                Spacer(Modifier.height(8.dp))
//
//                Text("Ingredients:")
//            }
//            items(it.extendedIngredients.size) { index ->
//                val ing = it.extendedIngredients[index]
//                Text("-${ing.amount} ${ing.unit} ${ing.name}")
//            }
//            item {
//                Spacer(Modifier.height(8.dp))
//                Text("Instructions")
//                Text(it.instructions ?: "No Instructions Available")
//                Spacer(Modifier.height(8.dp))
//
//                Spacer(Modifier.height(8.dp))
//                Text("Nutrition")
//            }
//
//            items(it.nutrition?.nutrients?.size ?: 0) { index ->
//                val n = it.nutrition!!.nutrients[index]
//                Text("${n.name}: ${n.amount}${n.unit}")
//            }
//            item{
//                RecipeItemWithMealPlannerButton(recipe=recipe)
//            }
//        }
//    }
//        ?: Text("Loading orn failed to load recipe details.....")
//}
//
//@Composable
//fun RecipeItemWithMealPlannerButton(recipe:Recipe) {
//    var showAddOptions by remember { mutableStateOf(false) }
//
//    Column(
//        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
//    ){
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            modifier = Modifier.fillMaxWidth()
//        ){
//            AsyncImage(
//                model=recipe.image,
//                contentDescription = recipe.title,
//                modifier = Modifier.width(100.dp).height(80.dp).padding(end=8.dp)
//            )
//            Column(
//                modifier = Modifier.weight(1f)
//            ){
//                Text(text=recipe.title)
//                TextButton(onClick = {
//                    showAddOptions!=showAddOptions
//                }) { Text(if(showAddOptions)"Cancel" else "Add to meal Planner")}
//            }
//        }
//
//    }
//    if(showAddOptions){
//        AddToMealPlannerForm(
//            recipeId=recipe.id,
//            title=recipe.title,
//            imageUrl=recipe.image,
//            onAdded={
//                showAddOptions=false
//                Toast.makeText(LocalContext.current,"Add to meal Planner",Toast.LENGTH_SHORT).show()
//            }
//        )
//    }
//
//}
//
//@Composable
//fun AddToMealPlannerForm(
//    recipeId: Int,
//    title: String,
//    imageUrl: String,
//    onAdded: () -> Unit
//) {
//    var selectedDay by remember { mutableStateOf("Monday") }
//    var selectedMealType by remember { mutableStateOf("Breakfast") }
//    val repository = remember { MealPlanRepository() }
//
//    Column {
//        DropdownMenuSelector("Day", selectedDay, listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")) {
//            selectedDay = it
//        }
//        DropdownMenuSelector("Meal Type", selectedMealType, listOf("Breakfast", "Lunch", "Dinner")) {
//            selectedMealType = it
//        }
//
//        Button(onClick = {
//            val item = MealPlanItem(
//                recipeId = recipeId,
//                recipeTitle = title,
//                recipeImage = imageUrl,
//                day = selectedDay,
//                mealType = selectedMealType
//            )
//            repository.addcmeal(item, onSuccess = onAdded, onFailure = {
//                Log.e("AddMeal", "Failed to add meal: ${it.message}")
//            })
//        }) {
//            Text("Confirm Add")package com.example.recepie_app_project_01.pages
//
//import android.annotation.SuppressLint
//import android.net.wifi.SoftApConfiguration
//import android.util.Log
//import android.widget.Toast
//import androidx.compose.foundation.background
//
//import androidx.compose.foundation.layout.Column
//
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.Button
//import androidx.compose.material3.DropdownMenu
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextButton
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.NavHostController
//
//import coil.compose.AsyncImage
//import com.example.recepie_app_project_01.model.MealPlanItem
//import com.example.recepie_app_project_01.model.Recipe
//import com.example.recepie_app_project_01.viewmodel.RecipeDetailViewModel
//
////
////@Composable
////fun RecipeDetailPage(recipeId: Int,navController : NavHostController,viewModel: RecipeDetailViewModel= viewModel()){
////    val recipe by viewModel.recipeDetail.collectAsState()
////    LaunchedEffect(Unit) {
////        viewModel.loadRecipeDetail(recipeId)
////
////    }
////    recipe?.let {
////        LazyColumn(modifier = Modifier.padding(16.dp)) {
////            item {
////                Button(onClick = { navController.popBackStack() }) {
////                    Text("Back")
////                }
////
////                Spacer(modifier = Modifier.height(16.dp))
////                Text(text = it.title, fontSize = 24.sp)
////                AsyncImage(model = it.image, contentDescription = null)
////                Text(text = "Ready In ${it.readyInMinutes} mins")
////                Text(text = "Servings ${it.servings}")
////                Text(text = "Likes ${it.aggregateLikes}")
////                Spacer(Modifier.height(8.dp))
////
////                Text("Ingredients:")
////            }
////            items(it.extendedIngredients.size) { index ->
////                val ing = it.extendedIngredients[index]
////                Text("-${ing.amount} ${ing.unit} ${ing.name}")
////            }
////            item {
////                Spacer(Modifier.height(8.dp))
////                Text("Instructions")
////                Text(it.instructions ?: "No Instructions Available")
////                Spacer(Modifier.height(8.dp))
////
////                Spacer(Modifier.height(8.dp))
////                Text("Nutrition")
////            }
////
////            items(it.nutrition?.nutrients?.size ?: 0) { index ->
////                val n = it.nutrition!!.nutrients[index]
////                Text("${n.name}: ${n.amount}${n.unit}")
////            }
////            item{
////                RecipeItemWithMealPlannerButton(recipe=recipe)
////            }
////        }
////    }
////        ?: Text("Loading orn failed to load recipe details.....")
////}
////
////@Composable
////fun RecipeItemWithMealPlannerButton(recipe:Recipe) {
////    var showAddOptions by remember { mutableStateOf(false) }
////
////    Column(
////        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
////    ){
////        Row(
////            verticalAlignment = Alignment.CenterVertically,
////            modifier = Modifier.fillMaxWidth()
////        ){
////            AsyncImage(
////                model=recipe.image,
////                contentDescription = recipe.title,
////                modifier = Modifier.width(100.dp).height(80.dp).padding(end=8.dp)
////            )
////            Column(
////                modifier = Modifier.weight(1f)
////            ){
////                Text(text=recipe.title)
////                TextButton(onClick = {
////                    showAddOptions!=showAddOptions
////                }) { Text(if(showAddOptions)"Cancel" else "Add to meal Planner")}
////            }
////        }
////
////    }
////    if(showAddOptions){
////        AddToMealPlannerForm(
////            recipeId=recipe.id,
////            title=recipe.title,
////            imageUrl=recipe.image,
////            onAdded={
////                showAddOptions=false
////                Toast.makeText(LocalContext.current,"Add to meal Planner",Toast.LENGTH_SHORT).show()
////            }
////        )
////    }
////
////}
////
////@Composable
////fun AddToMealPlannerForm(
////    recipeId: Int,
////    title: String,
////    imageUrl: String,
////    onAdded: () -> Unit
////) {
////    var selectedDay by remember { mutableStateOf("Monday") }
////    var selectedMealType by remember { mutableStateOf("Breakfast") }
////    val repository = remember { MealPlanRepository() }
////
////    Column {
////        DropdownMenuSelector("Day", selectedDay, listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")) {
////            selectedDay = it
////        }
////        DropdownMenuSelector("Meal Type", selectedMealType, listOf("Breakfast", "Lunch", "Dinner")) {
////            selectedMealType = it
////        }
////
////        Button(onClick = {
////            val item = MealPlanItem(
////                recipeId = recipeId,
////                recipeTitle = title,
////                recipeImage = imageUrl,
////                day = selectedDay,
////                mealType = selectedMealType
////            )
////            repository.addcmeal(item, onSuccess = onAdded, onFailure = {
////                Log.e("AddMeal", "Failed to add meal: ${it.message}")
////            })
////        }) {
////            Text("Confirm Add")
////        }
////    }
////}
////
////
//
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.DropdownMenuItem
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.ui.zIndex
//import com.example.recepie_app_project_01.model.MealPlanRepository
//import com.example.recepie_app_project_01.viewmodel.MealPlannerViewModel
//
//@Composable
//fun RecipeDetailPage(
//    recipeId: Int,
//    navController: NavHostController,
//    viewModel: RecipeDetailViewModel = viewModel()
//) {
//    val recipeDetailResponse by viewModel.recipeDetail.collectAsState()
//
//    LaunchedEffect(Unit) {
//        viewModel.loadRecipeDetail(recipeId)
//    }
//
//    recipeDetailResponse?.let { response ->
//        LazyColumn(modifier = Modifier.padding(16.dp)) {
//            item {
//                Button(onClick = { navController.popBackStack() }) {
//                    Text("Back")
//                }
//
//                Spacer(modifier = Modifier.height(16.dp))
//                Text(text = response.title, fontSize = 24.sp)
//                AsyncImage(model = response.image, contentDescription = null)
//                Text(text = "Ready In ${response.readyInMinutes} mins")
//                Text(text = "Servings: ${response.servings}")
//                Text(text = "Likes: ${response.aggregateLikes}")
//                Spacer(Modifier.height(8.dp))
//                Text("Ingredients:")
//            }
//            items(response.extendedIngredients) { ing ->
//                Text("- ${ing.amount} ${ing.unit} ${ing.name}")
//            }
//            item {
//                Spacer(Modifier.height(8.dp))
//                Text("Instructions")
//                Text(response.instructions ?: "No Instructions Available")
//
//                Spacer(Modifier.height(8.dp))
//                Text("Nutrition")
//            }
//            items(response.nutrition?.nutrients ?: emptyList()) { n ->
//                Text("${n.name}: ${n.amount}${n.unit}")
//            }
//            item {
//                val recipe = Recipe(
//                    id = response.id,
//                    title = response.title,
//                    image = response.image,
//                    imageType = response.image
//                )
//                RecipeItemWithMealPlannerButton(recipe = recipe)
//            }
//        }
//    } ?: Text("Loading or failed to load recipe details...")
//}
//
//@Composable
//fun RecipeItemWithMealPlannerButton(recipe: Recipe) {
//    var showAddOptions by remember { mutableStateOf(false) }
//    val context = LocalContext.current
//    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
//        Row(verticalAlignment = Alignment.CenterVertically) {
//            AsyncImage(
//                model = recipe.image,
//                contentDescription = recipe.title,
//                modifier = Modifier
//                    .width(100.dp)
//                    .height(80.dp)
//                    .padding(end = 8.dp)
//            )
//            Column(modifier = Modifier.weight(1f)) {
//                Text(text = recipe.title)
//                TextButton(onClick = {
//                    showAddOptions = !showAddOptions
//                }) {
//                    Text(if (showAddOptions) "Cancel" else "Add to Meal Planner")
//                }
//            }
//        }
//
//        if (showAddOptions) {
//            AddToMealPlannerForm(
//                recipeId = recipe.id,
//                title = recipe.title,
//                imageUrl = recipe.image,
//                onAdded = {
//                    showAddOptions = false
//                    Toast.makeText(context, "Added to meal planner", Toast.LENGTH_SHORT).show()
//                }
//            )
//        }
//    }
//}
//
////@SuppressLint("RememberReturnType")
////@Composable
////fun AddToMealPlannerForm(
////    recipeId: Int,
////    title: String,
////    imageUrl: String,
////    onAdded: () -> Unit
////) {
////    var selectedDay by remember { mutableStateOf("Monday") }
////    var selectedMealType by remember { mutableStateOf("Breakfast") }
////    val mealPlannerViewModel = viewModel<MealPlannerViewModel>()
////
////    Column {
////        DropdownMenuSelector(
////            label = "Day",
////            selectedOption = selectedDay,
////            options = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
////        ) {
////            selectedDay = it
////        }
////
////        DropdownMenuSelector(
////            label = "Meal Type",
////            selectedOption = selectedMealType,
////            options = listOf("Breakfast", "Lunch", "Dinner")
////        ) {
////            selectedMealType = it
////        }
////
////        Button(onClick = {
////            val item = MealPlanItem(
////                recipeId = recipeId,
////                recipeTitle = title,
////                recipeImage = imageUrl,
////                day = selectedDay,
////                mealType = selectedMealType
////            )
////            mealPlannerViewModel.addMeal(
////                item = item,
////                onSuccess = onAdded,
////                onFailure = {
////                    Log.e("AddMeal", "Failed to add meal: ${it.message}")
////                }
////            )
////        }) {
////            Text("Confirm Add")
////        }
////    }
////}
////
////
////
////@Composable
////fun DropdownMenuSelector(
////    label: String,
////    selectedOption: String,
////    options: List<String>,
////    onOptionSelected: (String) -> Unit
////) {
////    var expanded by remember { mutableStateOf(false) }
////
////    Column(modifier = Modifier.padding(8.dp)) {
////        Text(text = "$label: $selectedOption", modifier = Modifier.padding(bottom = 4.dp))
////
////        Box(modifier = Modifier
////            .fillMaxWidth()
////            .zIndex(1f) // important for dropdown visibility
////        ) {
////            Button(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
////                Text("Select $label")
////            }
////
////            DropdownMenu(
////                expanded = expanded,
////                onDismissRequest = { expanded = false },
////                modifier = Modifier
////                    .fillMaxWidth()
////                    .background(MaterialTheme.colorScheme.surface)
////            ) {
////                options.forEach { option ->
////                    DropdownMenuItem(
////                        text = { Text(option) },
////                        onClick = {
////                            onOptionSelected(option)
////                            expanded = false
////                        }
////                    )
////                }
////            }
////        }
////    }
////}
//
//@Composable
//fun AddToMealPlannerForm(
//    recipeId: Int,
//    title: String,
//    imageUrl: String,
//    onAdded: () -> Unit
//) {
//    var selectedDay by remember { mutableStateOf("Monday") }
//    var selectedMealType by remember { mutableStateOf("Breakfast") }
//    val mealPlannerViewModel: MealPlannerViewModel = viewModel()
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//        Column(modifier = Modifier
//            .fillMaxWidth()
//            .verticalScroll(rememberScrollState()) // Important if inside LazyColumn or constrained parent
//        ) {
//            DropdownMenuSelector(
//                label = "Day",
//                selectedOption = selectedDay,
//                options = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
//            ) {
//                selectedDay = it
//            }
//
//            DropdownMenuSelector(
//                label = "Meal Type",
//                selectedOption = selectedMealType,
//                options = listOf("Breakfast", "Lunch", "Dinner")
//            ) {
//                selectedMealType = it
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            Button(onClick = {
//                val item = MealPlanItem(
//                    recipeId = recipeId,
//                    recipeTitle = title,
//                    recipeImage = imageUrl,
//                    day = selectedDay,
//                    mealType = selectedMealType
//                )
//                mealPlannerViewModel.addMeal(
//                    item = item,
//                    onSuccess = onAdded,
//                    onFailure = {
//                        Log.e("AddMeal", "Failed to add meal: ${it.message}")
//                    }
//                )
//            }) {
//                Text("Confirm Add")
//            }
//        }
//    }
//}
//
//@Composable
//fun DropdownMenuSelector(
//    label: String,
//    selectedOption: String,
//    options: List<String>,
//    onOptionSelected: (String) -> Unit
//) {
//    var expanded by remember { mutableStateOf(false) }
//
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(8.dp)
//            .zIndex(1f) // Ensures dropdown appears on top
//    ) {
//        Text(text = "$label: $selectedOption", modifier = Modifier.padding(bottom = 4.dp))
//
//        Box(modifier = Modifier.fillMaxWidth()) {
//            Button(
//                onClick = { expanded = true },
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Text("Select $label")
//            }
//
//            DropdownMenu(
//                expanded = expanded,
//                onDismissRequest = { expanded = false },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(MaterialTheme.colorScheme.surface)
//            ) {
//                options.forEach { option ->
//                    DropdownMenuItem(
//                        text = { Text(option) },
//                        onClick = {
//                            onOptionSelected(option)
//                            expanded = false
//                        }
//                    )
//                }
//            }
//        }
//    }
//}
//        }
//    }
//}
//
//

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.zIndex
import com.example.recepie_app_project_01.model.MealPlanRepository
import com.example.recepie_app_project_01.viewmodel.MealPlannerViewModel

//@Composable
//fun RecipeDetailPage(
//    recipeId: Int,
//    navController: NavHostController,
//    viewModel: RecipeDetailViewModel = viewModel()
//) {
//    val recipeDetailResponse by viewModel.recipeDetail.collectAsState()
//
//    LaunchedEffect(Unit) {
//        viewModel.loadRecipeDetail(recipeId)
//    }
//
//    recipeDetailResponse?.let { response ->
//        LazyColumn(modifier = Modifier.padding(16.dp)) {
//            item {
//                Button(onClick = { navController.popBackStack() }) {
//                    Text("Back")
//                }
//
//                Spacer(modifier = Modifier.height(16.dp))
//                Text(text = response.title, fontSize = 24.sp)
//                AsyncImage(model = response.image, contentDescription = null)
//                Text(text = "Ready In ${response.readyInMinutes} mins")
//                Text(text = "Servings: ${response.servings}")
//                Text(text = "Likes: ${response.aggregateLikes}")
//                Spacer(Modifier.height(8.dp))
//                Text("Ingredients:")
//            }
//            items(response.extendedIngredients) { ing ->
//                Text("- ${ing.amount} ${ing.unit} ${ing.name}")
//            }
//            item {
//                Spacer(Modifier.height(8.dp))
//                Text("Instructions")
//                Text(response.instructions ?: "No Instructions Available")
//
//                Spacer(Modifier.height(8.dp))
//                Text("Nutrition")
//            }
//            items(response.nutrition?.nutrients ?: emptyList()) { n ->
//                Text("${n.name}: ${n.amount}${n.unit}")
//            }
//            item {
//                val recipe = Recipe(
//                    id = response.id,
//                    title = response.title,
//                    image = response.image,
//                    imageType = response.image
//                )
//                RecipeItemWithMealPlannerButton(recipe = recipe)
//            }
//        }
//    } ?: Text("Loading or failed to load recipe details...")
//}

@Composable
fun RecipeDetailPage(
    recipeId: Int,
    navController: NavHostController,
    viewModel: RecipeDetailViewModel = viewModel()
) {
    val recipeDetailResponse by viewModel.recipeDetail.collectAsState()
    var showAddOptions by remember { mutableStateOf(false) }
    val context= LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadRecipeDetail(recipeId)
    }

    recipeDetailResponse?.let { response ->
        val recipe = Recipe(
            id = response.id,
            title = response.title,
            image = response.image,
            imageType = response.image
        )

        Column(modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())) {

            Button(onClick = { navController.popBackStack() }) {
                Text("Back")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = response.title, fontSize = 24.sp)
            AsyncImage(model = response.image, contentDescription = null)
            Text(text = "Ready In ${response.readyInMinutes} mins")
            Text(text = "Servings: ${response.servings}")
            Text(text = "Likes: ${response.aggregateLikes}")

            Spacer(Modifier.height(8.dp))
            Text("Ingredients:")
            response.extendedIngredients.forEach { ing ->
                Text("- ${ing.amount} ${ing.unit} ${ing.name}")
            }

            Spacer(Modifier.height(8.dp))
            Text("Instructions")
            Text(response.instructions ?: "No Instructions Available")

            Spacer(Modifier.height(8.dp))
            Text("Nutrition")
            response.nutrition?.nutrients?.forEach { n ->
                Text("${n.name}: ${n.amount}${n.unit}")
            }

            Spacer(Modifier.height(16.dp))

            // Add to Meal Planner Toggle
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = recipe.image,
                    contentDescription = recipe.title,
                    modifier = Modifier
                        .width(100.dp)
                        .height(80.dp)
                        .padding(end = 8.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = recipe.title)
                    TextButton(onClick = {
                        showAddOptions = !showAddOptions
                    }) {
                        Text(if (showAddOptions) "Cancel" else "Add to Meal Planner")
                    }
                }
            }

            if (showAddOptions) {
                AddToMealPlannerForm(
                    recipeId = recipe.id,
                    title = recipe.title,
                    imageUrl = recipe.image,
                    onAdded = {
                        showAddOptions = false
                        Toast.makeText(context, "Added to meal planner", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    } ?: Text("Loading or failed to load recipe details...")
}

@Composable
fun RecipeItemWithMealPlannerButton(recipe: Recipe) {
    var showAddOptions by remember { mutableStateOf(false) }
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = recipe.image,
                contentDescription = recipe.title,
                modifier = Modifier
                    .width(100.dp)
                    .height(80.dp)
                    .padding(end = 8.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(text = recipe.title)
                TextButton(onClick = {
                    showAddOptions = !showAddOptions
                }) {
                    Text(if (showAddOptions) "Cancel" else "Add to Meal Planner")
                }
            }
        }

        if (showAddOptions) {
            AddToMealPlannerForm(
                recipeId = recipe.id,
                title = recipe.title,
                imageUrl = recipe.image,
                onAdded = {
                    showAddOptions = false
                    Toast.makeText(context, "Added to meal planner", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }
}

//@SuppressLint("RememberReturnType")
//@Composable
//fun AddToMealPlannerForm(
//    recipeId: Int,
//    title: String,
//    imageUrl: String,
//    onAdded: () -> Unit
//) {
//    var selectedDay by remember { mutableStateOf("Monday") }
//    var selectedMealType by remember { mutableStateOf("Breakfast") }
//    val mealPlannerViewModel = viewModel<MealPlannerViewModel>()
//
//    Column {
//        DropdownMenuSelector(
//            label = "Day",
//            selectedOption = selectedDay,
//            options = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
//        ) {
//            selectedDay = it
//        }
//
//        DropdownMenuSelector(
//            label = "Meal Type",
//            selectedOption = selectedMealType,
//            options = listOf("Breakfast", "Lunch", "Dinner")
//        ) {
//            selectedMealType = it
//        }
//
//        Button(onClick = {
//            val item = MealPlanItem(
//                recipeId = recipeId,
//                recipeTitle = title,
//                recipeImage = imageUrl,
//                day = selectedDay,
//                mealType = selectedMealType
//            )
//            mealPlannerViewModel.addMeal(
//                item = item,
//                onSuccess = onAdded,
//                onFailure = {
//                    Log.e("AddMeal", "Failed to add meal: ${it.message}")
//                }
//            )
//        }) {
//            Text("Confirm Add")
//        }
//    }
//}
//
//
//
//@Composable
//fun DropdownMenuSelector(
//    label: String,
//    selectedOption: String,
//    options: List<String>,
//    onOptionSelected: (String) -> Unit
//) {
//    var expanded by remember { mutableStateOf(false) }
//
//    Column(modifier = Modifier.padding(8.dp)) {
//        Text(text = "$label: $selectedOption", modifier = Modifier.padding(bottom = 4.dp))
//
//        Box(modifier = Modifier
//            .fillMaxWidth()
//            .zIndex(1f) // important for dropdown visibility
//        ) {
//            Button(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
//                Text("Select $label")
//            }
//
//            DropdownMenu(
//                expanded = expanded,
//                onDismissRequest = { expanded = false },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(MaterialTheme.colorScheme.surface)
//            ) {
//                options.forEach { option ->
//                    DropdownMenuItem(
//                        text = { Text(option) },
//                        onClick = {
//                            onOptionSelected(option)
//                            expanded = false
//                        }
//                    )
//                }
//            }
//        }
//    }
//}

@Composable
fun AddToMealPlannerForm(
    recipeId: Int,
    title: String,
    imageUrl: String,
    onAdded: () -> Unit
) {
    var selectedDay by remember { mutableStateOf("Monday") }
    var selectedMealType by remember { mutableStateOf("Breakfast") }
    val mealPlannerViewModel: MealPlannerViewModel = viewModel()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()) // Important if inside LazyColumn or constrained parent
        ) {
            DropdownMenuSelector(
                label = "Day",
                selectedOption = selectedDay,
                options = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
            ) {
                selectedDay = it
            }

            DropdownMenuSelector(
                label = "Meal Type",
                selectedOption = selectedMealType,
                options = listOf("Breakfast", "Lunch", "Dinner")
            ) {
                selectedMealType = it
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                val item = MealPlanItem(
                    recipeId = recipeId,
                    recipeTitle = title,
                    recipeImage = imageUrl,
                    day = selectedDay,
                    mealType = selectedMealType
                )
                mealPlannerViewModel.addMeal(
                    item = item,
                    onSuccess = onAdded,
                    onFailure = {
                        Log.e("AddMeal", "Failed to add meal: ${it.message}")
                    }
                )
            }) {
                Text("Confirm Add")
            }
        }
    }
}

@Composable
fun DropdownMenuSelector(
    label: String,
    selectedOption: String,
    options: List<String>,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .zIndex(1f) // Ensures dropdown appears on top
    ) {
        Text(text = "$label: $selectedOption", modifier = Modifier.padding(bottom = 4.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Select $label")
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onOptionSelected(option)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}