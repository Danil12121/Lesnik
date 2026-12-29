package com.example.lesnik.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lesnik.SessionManager
import com.example.lesnik.hunting.HuntingScreen
import com.example.lesnik.features.login.LoginScreen

object Routes {
    const val LOGIN = "login"
    const val HUNTING = "hunting_map"
    const val MAIN = "main"
    const val LIBRARY = "library"
}

@Composable
fun AppNavigation() {
    val context = LocalContext.current.applicationContext
    val sessionManager = remember { SessionManager(context) }
    val navController = rememberNavController()

    val startDestination = remember {
        if (sessionManager.isLoggedIn()) Routes.MAIN else Routes.LOGIN
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginClick = {
                    sessionManager.setLoggedIn(true)
                    navController.navigate(Routes.MAIN) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.MAIN) {
            MainScreen(
                onOpenHunting = {
                    navController.navigate(Routes.HUNTING) { launchSingleTop = true }
                },
                onOpenLibrary = {
                    navController.navigate(Routes.LIBRARY) {
                        launchSingleTop = true
                    }
                },
                onLogout = {
                    sessionManager.setLoggedIn(false)
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HUNTING) {
            HuntingScreen(onExit = { navController.popBackStack() })
        }

        composable(Routes.LIBRARY) {
            LibraryScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}