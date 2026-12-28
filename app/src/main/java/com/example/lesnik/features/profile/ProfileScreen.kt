package com.example.lesnik.features.profile

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.lesnik.R
import com.example.lesnik.features.PlaceholderContainer
import com.example.lesnik.ui.theme.LesnikIndicator

@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    PlaceholderContainer(title = stringResource(R.string.profile_screen_title)) {
        Button(
            onClick = onLogout,
            colors = buttonColors(containerColor = LesnikIndicator)
        ) {
            Text(stringResource(R.string.logout_button))
        }
    }
}
