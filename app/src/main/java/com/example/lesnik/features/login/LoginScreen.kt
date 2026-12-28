package com.example.lesnik.features.login

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.lesnik.features.PlaceholderContainer
import com.example.lesnik.navigation.LesnikIndicator

@Composable
fun LoginScreen(onLoginClick: () -> Unit) {
    PlaceholderContainer(title = "Экран входа") {
        Button(
            onClick = onLoginClick,
            colors = ButtonDefaults.buttonColors(containerColor = LesnikIndicator)
        ) {
            Text("Войти")
        }
    }
}