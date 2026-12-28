package com.example.lesnik.navigation

import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.example.lesnik.ui.theme.LesnikBarBg
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikIndicator
import com.example.lesnik.ui.theme.LesnikUnselected
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

data class BottomNavItem(
    val titleRes: Int,
    val icon: ImageVector
)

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
            val titleText = stringResource(item.titleRes)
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
                        contentDescription = titleText
                    )
                },
                label = { Text(text = titleText) },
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
