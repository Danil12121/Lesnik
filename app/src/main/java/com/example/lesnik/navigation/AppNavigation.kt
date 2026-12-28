package com.example.lesnik.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lesnik.R
import com.example.lesnik.SessionManager
import com.example.lesnik.features.MockData
import com.example.lesnik.features.PlaceholderContainer
import com.example.lesnik.features.login.LoginScreen

object Routes {
    const val LOGIN = "login"
    const val MAIN = "main"
    const val LIBRARY = "library"
    const val REGION_DETAIL = "region_detail/{regionId}"
    const val PREY_DETAIL = "prey_detail/{preyId}"

    fun regionDetail(regionId: Int) = "region_detail/$regionId"
    fun preyDetail(preyId: Int) = "prey_detail/$preyId"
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
                onRegionClick = { region ->
                    navController.navigate(Routes.regionDetail(region.id))
                },
                onPreyClick = { prey ->
                    navController.navigate(Routes.preyDetail(prey.id))
                },
                onLogout = {
                    sessionManager.setLoggedIn(false)
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.LIBRARY) {
            LibraryScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.REGION_DETAIL,
            arguments = listOf(navArgument("regionId") { type = NavType.IntType })
        ) { backStackEntry ->
            val regionId = backStackEntry.arguments?.getInt("regionId")
            val defaultRegionName = stringResource(R.string.default_region_name)
            val regionName = MockData.regions.find { it.id == regionId }?.name ?: defaultRegionName
            PlaceholderContainer(
                title = stringResource(R.string.region_detail_placeholder, regionName)
            )
        }

        composable(
            route = Routes.PREY_DETAIL,
            arguments = listOf(navArgument("preyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val preyId = backStackEntry.arguments?.getInt("preyId")
            val defaultPreyName = stringResource(R.string.default_prey_name)
            val preyName = MockData.preyList.find { it.id == preyId }?.name ?: defaultPreyName
            PlaceholderContainer(
                title = stringResource(R.string.prey_detail_placeholder, preyName)
            )
        }
    }
}
