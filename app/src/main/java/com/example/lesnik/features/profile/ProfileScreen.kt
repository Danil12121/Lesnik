package com.example.lesnik.features.profile

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.lesnik.features.PlaceholderContainer
import com.example.lesnik.navigation.LesnikIndicator

@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    PlaceholderContainer(title = "Профиль") {
        Button(
            onClick = onLogout,
            colors = buttonColors(containerColor = LesnikIndicator)
        ) {
            Text("Выйти")
        }

    }
}