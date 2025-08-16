package com.example.recepie_app_project_01.pages
import android.accounts.Account
import android.graphics.drawable.Icon
import android.icu.text.CaseMap.Title
import android.util.Log
import android.widget.Space
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalMapOf
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.recepie_app_project_01.AuthState
import com.example.recepie_app_project_01.AuthViewModel
import com.example.recepie_app_project_01.model.Ingredient
import com.example.recepie_app_project_01.model.Recipe
import com.example.recepie_app_project_01.viewmodel.HomeViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomePage(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    authViewModel: AuthViewModel,
    viewModel: HomeViewModel = viewModel()
) {
    val authState by authViewModel.authState.observeAsState()
    var query by remember { mutableStateOf("") }
    val suggestions by viewModel.suggestions.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val recipes by viewModel.recipes.collectAsState()

    LaunchedEffect(authState) {
        when (authState) {
            is AuthState.Unauthenticated -> navController.navigate("login")
            else -> Unit
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("HOME") },
                actions = {
                    IconButton(onClick = {
                        navController.navigate("mealPlanner")
                    }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Meal Planner")
                    }
                }
            )
        }
    ) {  paddingValue ->
    LazyColumn(
        contentPadding = paddingValue,
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {
            Text(
                text = "Handle your all cravings",
                textAlign = TextAlign.Center,
                fontSize = 44.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { authViewModel.signout() }) {
                Text(text = "Sign Out")
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Button(onClick = {
                viewModel.fetchRandomrecipe()
            }, modifier = Modifier.fillMaxWidth()) {
                Text("Get a random recipe")
            }
            if (errorMessage != null) {
                Text(
                    text = errorMessage ?: "",
                    color = androidx.compose.ui.graphics.Color.Red,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(recipes) { recipe ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().clickable {
                    navController.navigate(("recipe_detail/${recipe.id}"))
                }
                    .padding(vertical = 8.dp)
            ) {
                AsyncImage(
                    model = recipe.image,
                    contentDescription = recipe.title,
                    modifier = Modifier.width(100.dp).height(80.dp)
                )
                Text(recipe.title, fontSize = 18.sp)
            }
        }

        item {
            TextField(
                value = query,
                onValueChange = {
                    query = it
                    if (it.isNotBlank()) {
                        viewModel.fetchSuggestions(it)
                    } else {
                        viewModel.clearSuggestions()
                    }
                },
                label = { Text("Search Recipes....") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                trailingIcon = {
                    IconButton(onClick = { navController.navigate("search_results/${query}") }) {
                        Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )



            Spacer(modifier = Modifier.height(16.dp))

        }
        items(suggestions) { suggestion ->
            Text(
                text = "search ${suggestion.title}",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth()
                    .clickable {
                        navController.navigate("search_results/${suggestion.title}")
                    }
                    .padding(vertical = 4.dp)
            )

        }

    }
}
    }


@Composable
fun SearchPageResult( query:String, navController: NavHostController,viewModel: HomeViewModel= viewModel()){
    val recipes by viewModel.recipes.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    LaunchedEffect (query){
        viewModel.searchRecipes(query)
    }
    Column(modifier = Modifier.padding(16.dp)){
        Text("Search Results for \"$query\"", fontSize = 22.sp)
        Spacer(modifier = Modifier.padding(14.dp))
        if (errorMessage != null) {
            Text(
                text = errorMessage ?: "",
                color = androidx.compose.ui.graphics.Color.Red,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(recipes) { recipe:Recipe->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            navController.navigate("recipe_detail/${recipe.id}")
                        },

                    ) {
                    AsyncImage(
                        model = recipe.image,
                        contentDescription = recipe.title,
                        modifier = Modifier
                            .width(100.dp)
                            .height(80.dp)
                            .padding(end = 8.dp)
                    )
                    Text(
                        text = recipe.title,
                        fontSize = 18.sp,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item{
                Button(onClick = {

                }) { }
            }
        }

    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController){
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = false,
            onClick = { navController.navigate("home") }
        )


        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Blogs") },
            label = { Text("Blogs") },
            selected = false,
            onClick = { navController.navigate("blogs") }
        )


        NavigationBarItem(
            icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Account") },
            label = { Text("Account") },
            selected = false,
            onClick = { navController.navigate("account") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Ingredients") },
            label = { Text("Ingredients") },
            selected = false,
            onClick = { navController.navigate("ingredients") }
        )
    }
}

@Composable
fun AccountPage(){
    Text("this is account page")
}

@Composable
fun BlogPage(viewModel: HomeViewModel= viewModel()){
    val joke by viewModel.joke.collectAsState()
    val fact by viewModel.fact.collectAsState()
    val isLoadingFact by viewModel.isLoadingFact.collectAsState()
    val isLoadingJoke by viewModel.isLoadingJoke.collectAsState()
    Column {
        Text("this is blog page")
        Button(onClick = {
            viewModel.fetchFacts()
        }, modifier = Modifier.fillMaxWidth(),enabled = !isLoadingFact && !isLoadingJoke) {
            Text("Get a random fact")
        }

        Button(onClick = {
            viewModel.fetchJokes()
        }, modifier = Modifier.fillMaxWidth(),enabled = !isLoadingJoke && !isLoadingFact) {
            Text("get a random joke")
        }
        if (isLoadingFact) {
            CircularProgressIndicator()
        } else {
            fact?.let {
                Text("Fun fact:", style = MaterialTheme.typography.titleMedium)
                Text(it)
            }
        }
        if (isLoadingJoke) {
            CircularProgressIndicator()
        } else {
            joke?.let {
                Text("Jokes: ")
                Text(it)
            }
        }
    }
}


@Composable
fun IngredientPage(){
    Text("Ingredient [age")
}