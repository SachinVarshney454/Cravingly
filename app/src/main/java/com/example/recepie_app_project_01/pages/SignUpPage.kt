package com.example.recepie_app_project_01.pages
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.recepie_app_project_01.AuthState
import com.example.recepie_app_project_01.AuthViewModel

@Composable
fun SignUpPage(modifier: Modifier=Modifier,navController: NavController,authViewModel: AuthViewModel){
    Column(modifier= Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center){
        Text(text="Hello!!\n\nRegister to get started..", modifier = Modifier.fillMaxWidth().padding(start=20.dp),fontWeight = FontWeight.ExtraBold ,
            fontSize = 41.sp, fontFamily = FontFamily.Cursive)

        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmpassword by remember { mutableStateOf("") }
        val authState =authViewModel.authState.observeAsState()
        val context=LocalContext.current
        LaunchedEffect((authState.value)) {
            when(authState.value){
                is AuthState.Authenticated->navController.navigate("home")
                is AuthState.Error-> Toast.makeText(context,
                    (authState.value as AuthState.Error).message,Toast.LENGTH_SHORT).show()
                else -> Unit
            }}

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
            OutlinedTextField(value=email, onValueChange = {email=it}, label = { Text(text="Email") }, modifier = Modifier.fillMaxWidth(0.9f))
        }

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
            OutlinedTextField(value=password, onValueChange = {password=it}, label = { Text(text="Password") }, modifier = Modifier.fillMaxWidth(0.9f))
        }

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
            OutlinedTextField(value=confirmpassword, onValueChange = {confirmpassword=it}, label = { Text(text="Confirm Password") }, modifier = Modifier.fillMaxWidth(0.9f))
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
            Button(onClick = {
                authViewModel.signup(email, password,confirmpassword)
            },shape= RectangleShape, modifier = Modifier.fillMaxWidth(0.9f).padding(top=20.dp), enabled = authState.value!=AuthState.Loading){
                Text(text="Register")
            }
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomCenter){
            Text(text="Already have an account?", textAlign = TextAlign.Center)
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomCenter){
            Text(text="Login Now", textAlign = TextAlign.Center,color= Color.Gray, modifier = Modifier.clickable{
                navController.navigate("login")
            })
        }


    }
}