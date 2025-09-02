package com.devmayank.loginjcauth

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth // Added import
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog // Added import
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

@Composable
fun LoginScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var forgotPasswordDialogBox by remember { mutableStateOf(false) }

    val context = LocalContext.current // Context defined once for the whole screen
    val auth: FirebaseAuth = Firebase.auth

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
            Text(text = "Login")
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                if (email.isNotBlank() && password.isNotBlank()) {
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(
                                    context,
                                    "Login Successful!",
                                    Toast.LENGTH_SHORT
                                ).show()
                                navController.navigate("home") {
                                    popUpTo(navController.graph.startDestinationId) {
                                        inclusive = true
                                    }
                                    launchSingleTop = true
                                }
                            } else {
                                Toast.makeText(
                                    context,
                                    "Login Failed: ${task.exception?.message ?: "Invalid credentials"}",
                                    Toast.LENGTH_SHORT
                                ).show()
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
                Text(text = "Login")
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Forgot Password Dialog
            if (forgotPasswordDialogBox) {
                var resetEmail by remember { mutableStateOf("") }

                AlertDialog(
                    onDismissRequest = { forgotPasswordDialogBox = false },
                    title = { Text(text = "Forgot Password") },
                    text = {
                        OutlinedTextField(
                            value = resetEmail,
                            onValueChange = { resetEmail = it },
                            label = { Text(text = "Enter your email") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                if (resetEmail.isNotBlank()) {
                                    Firebase.auth.sendPasswordResetEmail(resetEmail)
                                        .addOnCompleteListener { task ->
                                            if (task.isSuccessful) {
                                                Toast.makeText(
                                                    context, // Use lowercase 'context'
                                                    "Check your email to reset password",
                                                    Toast.LENGTH_SHORT
                                                ).show() // Added .show()
                                                forgotPasswordDialogBox = false // Close dialog on success
                                            } else {
                                                Toast.makeText(
                                                    context, // Use lowercase 'context'
                                                    "Failed to send reset email: ${task.exception?.message ?: "Invalid email"}",
                                                    Toast.LENGTH_SHORT
                                                ).show() // Added .show()
                                            }
                                        }
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Please enter your email",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        ) {
                            Text("Submit")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { forgotPasswordDialogBox = false }) {
                            Text("Cancel")
                        }
                    }
                )
            } // This is the closing brace for if (forgotPasswordDialogBox)

            TextButton(onClick = { forgotPasswordDialogBox = true }) {
                Text(text = "Forgot Password?")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = {
                navController.navigate("signup")
            }) {
                Text(text = "Don't have an account? Sign Up")
            }
        }
    }
}
