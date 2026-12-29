package com.example.lesnik.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.integerResource
import com.example.lesnik.R
import com.example.lesnik.features.Paper
import com.example.lesnik.features.preyList.PreyItem
import com.example.lesnik.features.preyList.PreyListScreen
import com.example.lesnik.features.profile.ProfileScreen
import com.example.lesnik.features.regionsList.RegionItem
import com.example.lesnik.features.regionsList.RegionsListScreen

private val mainBottomItems = listOf(
    BottomNavItem(R.string.regions_tab, iconRes = R.drawable.navigation_map),
    BottomNavItem(R.string.prey_tab, iconRes = R.drawable.navigation_paw),
    BottomNavItem(R.string.profile_title, Icons.Outlined.Person, R.drawable.navigation_user)
)

@Composable
fun MainScreen(
    profileName: String?,
    onRegionClick: (RegionItem) -> Unit,
    onPreyClick: (PreyItem) -> Unit,
    onOpenLibrary: () -> Unit = {},
    onOpenSavedBooks: () -> Unit,
    onOpenLogin: (Boolean) -> Unit,
    onLogout: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { mainBottomItems.size })
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        containerColor = Paper,
        bottomBar = {
            AppBottomBar(
                items = mainBottomItems,
                pagerState = pagerState,
                coroutineScope = coroutineScope,
                useMainStyle = true
            )
        }
    ) { paddingValues ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.padding(paddingValues),
            beyondViewportPageCount = integerResource(R.integer.pager_beyond_viewport_count)
        ) { page ->
            when (page) {
                0 -> RegionsListScreen(onRegionClick = onRegionClick)
                1 -> PreyListScreen(onPreyClick = onPreyClick)
                2 -> ProfileScreen(
                    name = profileName,
                    isActive = pagerState.settledPage == page,
                    onOpenLogin = onOpenLogin,
                    onOpenSavedBooks = onOpenSavedBooks,
                    onLogout = onLogout
                )
            }
        }
    }
}