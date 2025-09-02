package com.devmayank.loginjcauth // Make sure this package name matches your project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun HomeScreen(navController: NavHostController) {
    val currentUser = Firebase.auth.currentUser
    val context = LocalContext.current // If you need context for Toasts or other actions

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
            Text(
                text = "Welcome!",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Display user's email if available
            currentUser?.email?.let { email ->
                Text(
                    text = "Logged in as: $email",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = {
                Firebase.auth.signOut()
                // Navigate back to login screen and clear back stack
                navController.navigate("login") {
                    popUpTo(navController.graph.startDestinationId) {
                        inclusive = true
                    }
                    launchSingleTop = true // Avoid multiple copies of the login screen
                }
                // Optionally show a toast message for logout
                // Toast.makeText(context, "Logged out", Toast.LENGTH_SHORT).show()
            }) {
                Text(text = "Logout")
            }
        }
    }
}

// Preview function for Android Studio
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    // For preview purposes, we can pass a dummy NavHostController
    // You might need to create a simple one or use a library that helps with NavController previews
    // For now, let's assume it's not strictly needed for this simple preview,
    // or you can create a no-op NavHostController if required by your preview setup.
    // val dummyNavController = NavHostController(LocalContext.current)
    MaterialTheme { // Wrap with your app's theme for accurate preview
        // HomeScreen(navController = dummyNavController) // This might cause issues if NavController is complex
        // For a simple visual preview without navigation logic:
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
                Text(
                    text = "Welcome!",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Logged in as: user@example.com",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = { /* Preview: No action */ }) {
                    Text(text = "Logout")
                }
            }
        }
    }
}

