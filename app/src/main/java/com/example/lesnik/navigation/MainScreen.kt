package com.example.lesnik.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.example.lesnik.features.preyList.PreyListScreen
import com.example.lesnik.features.profile.ProfileScreen
import com.example.lesnik.features.regionsList.RegionsListScreen

private val mainBottomItems = listOf(
    BottomNavItem("Регионы", Icons.Outlined.Map),
    BottomNavItem("Дичь", Icons.Outlined.Pets),
    BottomNavItem("Профиль", Icons.Outlined.Person)
)

@Composable
fun MainScreen(
    onOpenHunting: () -> Unit,
    onOpenLibrary: () -> Unit,
    onLogout: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { mainBottomItems.size })
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        containerColor = MyBackground,
        bottomBar = {
            AppBottomBar(
                items = mainBottomItems,
                pagerState = pagerState,
                coroutineScope = coroutineScope
            )
        }
    ) { paddingValues ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.padding(paddingValues),
            beyondViewportPageCount = 1
        ) { page ->
            when (page) {
                0 -> RegionsListScreen(onOpenHunting = onOpenHunting)
                1 -> PreyListScreen(
                    onOpenLibrary = onOpenLibrary
                )
                2 -> ProfileScreen(
                    onLogout = onLogout
                )
            }
        }
    }
}