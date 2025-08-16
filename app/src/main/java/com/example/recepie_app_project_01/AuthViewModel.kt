package com.example.recepie_app_project_01

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel :ViewModel(){
    private val auth:FirebaseAuth=FirebaseAuth.getInstance()
    private val _authState=MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState
    init{
        checkAuthStatus()
    }
    fun checkAuthStatus(){
        if(auth.currentUser==null){
            _authState.value=AuthState.Unauthenticated
        }else{
            _authState.value=AuthState.Authenticated
        }
    }

    fun login(email:String,password:String){
        if(email.isEmpty()){
            _authState.value=AuthState.Error("Email can't be empty")
            return
        }
        if(email.isEmpty()||password.isEmpty()){
            _authState.value=AuthState.Error("Password can't be empty")
            return
        }
        _authState.value = AuthState.Loading
        auth.signInWithEmailAndPassword(email,password).addOnCompleteListener{task->
            if(task.isSuccessful){
                _authState.value=AuthState.Authenticated
            }else{
                _authState.value=AuthState.Error(task.exception?.message?:"Something went wrong")
            }
        }
    }


    fun signup(email:String,password:String,confirmpassword:String){
        if(email.isEmpty()){
            _authState.value=AuthState.Error("Email can't be empty")
            return
        }
        if(email.isEmpty()||password.isEmpty()){
            _authState.value=AuthState.Error("Password can't be empty")
            return
        }
        if(confirmpassword.isEmpty()){
            _authState.value=AuthState.Error("Confirm Password can't be empty")
            return
        }
        if(password!=confirmpassword){
            _authState.value=AuthState.Error("Password and Confirm Password are not same")
            return
        }
        _authState.value = AuthState.Loading
        auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener{task->
//            if(task.isSuccessful){
//                _authState.value=AuthState.Authenticated
//            }else{
//                _authState.value=AuthState.Error(task.exception?.message?:"Something went wrong")
//            }
            if(task.isSuccessful){
                Log.d("AuthViewModel", "User registered successfully")
                _authState.value=AuthState.Authenticated
            }else{
                Log.e("AuthViewModel", "Error: ${task.exception?.message}")
                _authState.value=AuthState.Error(task.exception?.message ?: "Something went wrong")
            }
        }
    }

    fun signout(){
        auth.signOut()
        _authState.value=AuthState.Unauthenticated
    }
}
//to get the message that if the user is failed to login

sealed class AuthState{
    object Authenticated:AuthState()    //if authenticated then homepage
    object Unauthenticated:AuthState()  //if unauthenticated then on login page
    object Loading:AuthState()
    data class Error(val message:String):AuthState()  //if error occur show the error
}