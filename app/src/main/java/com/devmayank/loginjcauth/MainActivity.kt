package com.devmayank.loginjcauth

import com.google.firebase.FirebaseApp // <-- ADD THIS IMPORT

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.devmayank.loginjcauth.ui.theme.LoginJCAuthTheme

import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        FirebaseApp.initializeApp(this)
        setContent {
            LoginJCAuthTheme {
                AuthApp()


                }
            }
        }
    }

@Composable
fun AuthApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") { // Opening brace for NavHost builder
        composable("login") { LoginScreen(navController) }
        composable("signup") { SignUpScreen(navController) }
        composable("home") { HomeScreen(navController) }
    } // Closing brace for NavHost builder
}