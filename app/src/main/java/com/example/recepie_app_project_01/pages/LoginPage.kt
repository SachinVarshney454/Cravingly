package com.example.recepie_app_project_01.pages
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.recepie_app_project_01.AuthState
import com.example.recepie_app_project_01.AuthViewModel


@Composable
fun LoginPage(
    modifier: Modifier = Modifier,
    navController: NavController,
    authViewModel: AuthViewModel
) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        var email by remember{
            mutableStateOf("")
        }
        var password by remember{
            mutableStateOf("")
        }
        val authState =authViewModel.authState.observeAsState()
        val context= LocalContext.current
        LaunchedEffect((authState.value)) {
            when(authState.value){
                is AuthState.Authenticated->navController.navigate("home")
                is AuthState.Error-> Toast.makeText(context,
                    (authState.value as AuthState.Error).message, Toast.LENGTH_SHORT).show()
                else -> Unit
            }}

        Text(text = "Welcome Back..\n\nGlad to see you again!!", modifier = Modifier.fillMaxWidth().padding(start=20.dp),fontSize = 41.sp,
            fontFamily = FontFamily.Cursive, fontWeight = FontWeight.ExtraBold)

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
            OutlinedTextField(value=email, onValueChange = {email=it},label={ Text(text="Enter your Email") },
                modifier = Modifier.fillMaxWidth(0.9f).height(70.dp).padding(top=20.dp))
        }

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(text = "Enter your password") },
                modifier = Modifier.fillMaxWidth(0.9f).height(70.dp).padding(top = 10.dp)
            )
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                text = "Forget Password?",

                modifier = Modifier.fillMaxWidth(0.9f).clickable {},
                textAlign = TextAlign.End
            )
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
            Button(onClick = {
                authViewModel.login(email, password)
            },
                shape= RectangleShape, modifier = Modifier.fillMaxWidth(0.9f).padding(top=30.dp), enabled = authState.value!=AuthState.Loading){
                Text(text="Login")
            }
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomCenter) {
            Text(text = "Don't have an account?", textAlign = TextAlign.Center)

        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomCenter) {
            Text(text = "Register Here", textAlign = TextAlign.Center, modifier = Modifier.clickable{navController.navigate("signup")},color= Color.Blue)

        }
    }
}