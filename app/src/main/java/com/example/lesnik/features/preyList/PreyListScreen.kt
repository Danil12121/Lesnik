package com.example.lesnik.features.preyList
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.lesnik.R
import com.example.lesnik.features.PlaceholderContainer
import com.example.lesnik.navigation.LesnikIndicator

@Composable
fun PreyListScreen(onOpenLibrary: () -> Unit) {
    PlaceholderContainer(title = stringResource(R.string.prey_title)) {
        Button(
            onClick = onOpenLibrary,
            colors = ButtonDefaults.buttonColors(containerColor = LesnikIndicator)
        ) {
            Text(stringResource(R.string.library_open))
        }
    }
}
