package com.devmayank.loginjcauth

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext // Import LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun SignUpScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current // Get the current context

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Sign Up")
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") }
            )
            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") }
                // consider using  visualTransformation = PasswordVisualTransformation() for password fields
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                if (email.isNotBlank() && password.isNotBlank()) { // Good practice: check for blank fields
                    Firebase.auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(
                                    context,
                                    "User created successfully! Please log in.",
                                    Toast.LENGTH_SHORT
                                ).show() // Corrected Toast
                                navController.navigate("login") {
                                    popUpTo("signup") { inclusive = true }
                                }
                            } else {
                                Toast.makeText(
                                    context,
                                    "Sign Up Failed: ${task.exception?.message ?: "Unknown error"}", // Provide a fallback message
                                    Toast.LENGTH_SHORT
                                ).show() // Corrected Toast
                            }
                        }
                } else {
                    Toast.makeText(
                        context,
                        "Email and password cannot be empty.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }) {
                Text(text = "Sign Up")
            }
            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = { navController.navigate("login") }) {
                Text(text = "Already have an account? Login")
            }
        }
    }
}