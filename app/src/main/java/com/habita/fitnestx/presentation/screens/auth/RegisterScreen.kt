package com.habita.fitnestx.presentation.screens.auth

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun RegisterScreen(navController: NavController) {
    Text("Register Screen")
    Button(onClick = { navController.navigate("login") }) {
        Text("Go to Login")
    }

}