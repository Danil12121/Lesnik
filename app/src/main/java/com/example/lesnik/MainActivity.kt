package com.example.lesnik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lesnik.navigation.AppNavigation
import com.example.lesnik.ui.theme.LesnikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LesnikTheme {
                AppNavigation()
            }
        }
    }
}

