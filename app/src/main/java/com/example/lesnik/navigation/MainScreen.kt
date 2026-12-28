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
import androidx.compose.ui.res.integerResource
import com.example.lesnik.R
import com.example.lesnik.features.preyList.PreyItem
import com.example.lesnik.features.preyList.PreyListScreen
import com.example.lesnik.features.profile.ProfileScreen
import com.example.lesnik.features.regionsList.RegionItem
import com.example.lesnik.features.regionsList.RegionsListScreen
import com.example.lesnik.ui.theme.MyBackground

private val mainBottomItems = listOf(
    BottomNavItem(R.string.nav_regions, Icons.Outlined.Map),
    BottomNavItem(R.string.nav_prey, Icons.Outlined.Pets),
    BottomNavItem(R.string.nav_profile, Icons.Outlined.Person)
)

@Composable
fun MainScreen(
    onRegionClick: (RegionItem) -> Unit,
    onPreyClick: (PreyItem) -> Unit,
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
            beyondViewportPageCount = integerResource(R.integer.pager_beyond_viewport_count)
        ) { page ->
            when (page) {
                0 -> RegionsListScreen(onRegionClick = onRegionClick)
                1 -> PreyListScreen(onPreyClick = onPreyClick)
                2 -> ProfileScreen(onLogout = onLogout)
            }
        }
    }
}
