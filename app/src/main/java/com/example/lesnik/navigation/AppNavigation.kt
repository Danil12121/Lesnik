package com.example.lesnik.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lesnik.SessionManager
import com.example.lesnik.features.login.LoginScreen

object Routes {
    const val LOGIN = "login"
    const val MAIN = "main"
    const val LIBRARY = "library"
    const val LOGIN_ROUTE = "$LOGIN?register={register}"
    const val LIBRARY_ROUTE = "$LIBRARY?saved={saved}"
}

@Composable
fun AppNavigation() {
    val context = LocalContext.current.applicationContext
    val sessionManager = remember { SessionManager(context) }
    val navController = rememberNavController()
    var profileName by remember {
        mutableStateOf(sessionManager.profileName().takeIf { sessionManager.isLoggedIn() })
    }

    val startDestination = remember {
        if (sessionManager.isLoggedIn()) Routes.MAIN else Routes.LOGIN_ROUTE
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(
            Routes.LOGIN_ROUTE,
            arguments = listOf(navArgument("register") {
                type = NavType.BoolType
                defaultValue = false
            })
        ) { entry ->
            val fromProfile = navController.previousBackStackEntry?.destination?.route == Routes.MAIN
            fun openMain() {
                if (fromProfile) {
                    navController.popBackStack()
                } else {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            }
            LoginScreen(
                onLogin = { name ->
                    sessionManager.setLoggedIn(true, name)
                    profileName = sessionManager.profileName()
                    openMain()
                },
                onContinueAsGuest = ::openMain,
                startWithRegistration = entry.arguments?.getBoolean("register") == true
            )
        }

        composable(Routes.MAIN) {
            MainScreen(
                profileName = profileName,
                onOpenLibrary = {
                    navController.navigate(Routes.LIBRARY) {
                        launchSingleTop = true
                    }
                },
                onOpenSavedBooks = { navController.navigate("${Routes.LIBRARY}?saved=true") },
                onOpenLogin = { register -> navController.navigate("${Routes.LOGIN}?register=$register") },
                onLogout = {
                    sessionManager.setLoggedIn(false)
                    profileName = null
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            )
        }

        composable(
            Routes.LIBRARY_ROUTE,
            arguments = listOf(navArgument("saved") {
                type = NavType.BoolType
                defaultValue = false
            })
        ) { entry ->
            LibraryScreen(
                onBackClick = { navController.popBackStack() },
                startOnSaved = entry.arguments?.getBoolean("saved") == true
            )
        }
    }
}
