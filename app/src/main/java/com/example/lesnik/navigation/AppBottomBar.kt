package com.example.lesnik.navigation

import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

data class BottomNavItem(
    val title: String,
    val icon: ImageVector
)

val MyBackground = Color(0xFFF4F1EA)
val LesnikBarBg = Color(0xFFFAF8F4)
val LesnikGreen = Color(0xFF2E4434)
val LesnikIndicator = Color(0xFFDCE5DC)
val LesnikUnselected = Color(0xFF6E6C64)

@Composable
fun AppBottomBar(
    items: List<BottomNavItem>,
    pagerState: PagerState,
    coroutineScope: CoroutineScope
) {
    NavigationBar(
        containerColor = LesnikBarBg
    ) {
        items.forEachIndexed { index, item ->
            val selected = pagerState.currentPage == index
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title
                    )
                },
                label = { Text(text = item.title) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = LesnikGreen,
                    selectedTextColor = LesnikGreen,
                    indicatorColor = LesnikIndicator,
                    unselectedIconColor = LesnikUnselected,
                    unselectedTextColor = LesnikUnselected
                )
            )
        }
    }
}