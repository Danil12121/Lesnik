package com.example.lesnik.features.login

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.lesnik.R
import com.example.lesnik.features.PlaceholderContainer
import com.example.lesnik.ui.theme.LesnikIndicator

@Composable
fun LoginScreen(onLoginClick: () -> Unit) {
    PlaceholderContainer(title = stringResource(R.string.login_screen_title)) {
        Button(
            onClick = onLoginClick,
            colors = ButtonDefaults.buttonColors(containerColor = LesnikIndicator)
        ) {
            Text(stringResource(R.string.login_button))
        }
    }
}
