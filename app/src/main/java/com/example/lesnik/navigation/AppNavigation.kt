package com.example.lesnik.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.lesnik.features.preyList.PreyDetailScreen
import com.example.lesnik.hunting.HuntingScreen
import java.net.URLDecoder
import java.net.URLEncoder

object Routes {
    const val LOGIN = "login"
    const val HUNTING = "hunting_map"
    const val MAIN = "main"
    const val LIBRARY = "library"
    const val LOGIN_ROUTE = "$LOGIN?register={register}"
    const val LIBRARY_ROUTE = "$LIBRARY?saved={saved}"
    const val REGION_DETAIL = "region_detail/{regionId}"
    const val PREY_DETAIL = "prey_detail/{preyId}"
    const val HUNTING_ROUTE = "$HUNTING?regionId={regionId}&regionName={regionName}"

    fun hunting(regionId: Int? = null, regionName: String? = null): String {
        return when {
            regionId != null && !regionName.isNullOrEmpty() ->
                "$HUNTING?regionId=$regionId&regionName=${URLEncoder.encode(regionName, "UTF-8")}"
            regionId != null ->
                "$HUNTING?regionId=$regionId"
            !regionName.isNullOrEmpty() ->
                "$HUNTING?regionName=${URLEncoder.encode(regionName, "UTF-8")}"
            else -> HUNTING
        }
    }
    fun regionDetail(regionId: Int) = "region_detail/$regionId"
    fun preyDetail(preyId: Int) = "prey_detail/$preyId"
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
                startWithRegistration = entry.arguments?.getBoolean("register") == true,
                onBackClick = if (fromProfile) { { navController.popBackStack() } } else null
            )
        }

        composable(Routes.MAIN) {
            MainScreen(
                profileName = profileName,
                onRegionClick = { region ->
                    navController.navigate(Routes.hunting(region.id, region.name)) {
                        launchSingleTop = true
                    }
                },
                onPreyClick = { prey ->
                    navController.navigate(Routes.preyDetail(prey.id))
                },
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
            route = Routes.HUNTING_ROUTE,
            arguments = listOf(
                navArgument("regionId") {
                    type = NavType.IntType
                    defaultValue = -1
                },
                navArgument("regionName") {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) { backStackEntry ->
            val regionIdArg = backStackEntry.arguments?.getInt("regionId")?.takeIf { it != -1 }
            val rawRegionNameArg = backStackEntry.arguments?.getString("regionName")?.takeIf { it.isNotEmpty() }
            val regionNameArg = rawRegionNameArg?.let {
                try { URLDecoder.decode(it, "UTF-8") } catch (_: Exception) { it }
            }
            val resolvedRegionName = regionNameArg ?: MockData.regions.find { it.id == regionIdArg }?.name

            HuntingScreen(
                regionId = regionIdArg,
                regionName = resolvedRegionName,
                onExit = { navController.popBackStack() },
                onPreyClick = { preyId ->
                    navController.navigate(Routes.preyDetail(preyId))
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

        composable(
            route = Routes.REGION_DETAIL,
            arguments = listOf(navArgument("regionId") { type = NavType.IntType })
        ) { backStackEntry ->
            val regionId = backStackEntry.arguments?.getInt("regionId")
            val defaultRegionName = stringResource(R.string.default_region_name)
            val regionName = MockData.regions.find { it.id == regionId }?.name ?: defaultRegionName
            PlaceholderContainer(
                title = stringResource(R.string.region_detail_placeholder, regionName),
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.PREY_DETAIL,
            arguments = listOf(navArgument("preyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val preyId = backStackEntry.arguments?.getInt("preyId") ?: 1
            PreyDetailScreen(
                preyId = preyId,
                onBackClick = { navController.popBackStack() },
                onOpenLibrary = {
                    navController.navigate(Routes.LIBRARY) {
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
