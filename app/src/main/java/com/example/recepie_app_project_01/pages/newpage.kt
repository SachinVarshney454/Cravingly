//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Search
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import coil.compose.AsyncImage
//
////// Sample data class - make sure this matches your model
////data class Recipe(val id: Int, val title: String, val image: String)
////
////@Composable
////fun HomePagePreviewable() {
////    // Use sample recipes for preview
////    val recipes = listOf(
////        Recipe(1, "Spaghetti Bolognese", "https://spoonacular.com/recipeImages/716429-312x231.jpg"),
////        Recipe(2, "Chicken Alfredo", "https://spoonacular.com/recipeImages/715538-312x231.jpg"),
////        Recipe(3, "Vegetable Stir Fry", "https://spoonacular.com/recipeImages/716429-312x231.jpg"),
////    )
////    val errorMessage: String? = null
////    var query by remember { mutableStateOf("") }
////
////    Column(
////        modifier = Modifier
////            .fillMaxSize()
////            .padding(16.dp)
////    ) {
////        Text(
////            text = "This is home page",
////            textAlign = TextAlign.Center,
////            fontSize = 44.sp,
////            modifier = Modifier.fillMaxWidth()
////        )
////        Spacer(modifier = Modifier.height(16.dp))
////
////        Button(onClick = { /* no-op for preview */ }) {
////            Text(text = "Sign Out")
////        }
////
////        Spacer(modifier = Modifier.height(16.dp))
////
////        TextField(
////            value = query,
////            onValueChange = { query = it },
////            label = { Text("Search Recipes....") },
////            modifier = Modifier.fillMaxWidth(),
////            singleLine = true,
////            trailingIcon = {
////                IconButton(onClick = { /* no-op for preview */ }) {
////                    Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
////                }
////            }
////        )
////
////        if (errorMessage != null) {
////            Text(
////                text = errorMessage ?: "",
////                color = Color.Red,
////                modifier = Modifier.padding(top = 8.dp)
////            )
////        }
////
////        Spacer(modifier = Modifier.height(16.dp))
////
////        LazyColumn {
////            items(recipes) { recipe ->
////                Row(
////                    verticalAlignment = Alignment.CenterVertically,
////                    modifier = Modifier
////                        .fillMaxWidth()
////                        .padding(8.dp)
////                ) {
////                    AsyncImage(
////                        model = recipe.image,
////                        contentDescription = recipe.title,
////                        modifier = Modifier
////                            .size(80.dp)
////                            .padding(end = 8.dp)
////                    )
////                    Text(
////                        text = recipe.title,
////                        modifier = Modifier.weight(1f),
////                        fontSize = 18.sp
////                    )
////                }
////            }
////        }
////    }
////}
////
////@Preview(showBackground = true, showSystemUi = true)
////@Composable
////fun PreviewHomePage() {
////    HomePagePreviewable()
//
//
//@Composable
//fun AddToMealPlannerFormPreview() {
//    var selectedDay by remember { mutableStateOf("Monday") }
//    var selectedMealType by remember { mutableStateOf("Breakfast") }
//
//    Box(modifier = Modifier
//        .fillMaxSize()
//        .padding(16.dp)
//    ) {
//        Column {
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
//            Button(onClick = {
//                Log.d("MealPlanner", "Day: $selectedDay, Meal: $selectedMealType")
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
//    Column(modifier = Modifier
//        .padding(8.dp)
//        .zIndex(1f)
//    ) {
//        Text(text = "$label: $selectedOption", modifier = Modifier.padding(bottom = 4.dp))
//
//        Box(modifier = Modifier
//            .fillMaxWidth()
//            .background(MaterialTheme.colorScheme.background)
//        ) {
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
//}}