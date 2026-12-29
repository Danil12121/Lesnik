package com.example.lesnik.navigation

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.features.Leaf
import com.example.lesnik.features.LightPine
import com.example.lesnik.features.MutedInk
import com.example.lesnik.features.Pine
import com.example.lesnik.features.ProfileBorder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

data class BottomNavItem(
    val title: Int,
    val icon: ImageVector? = null,
    val iconRes: Int? = null
)

val MyBackground: Color
    @Composable get() = colorResource(R.color.lesnik_background)
val LesnikBarBg: Color
    @Composable get() = colorResource(R.color.lesnik_bar_background)
val LesnikGreen: Color
    @Composable get() = colorResource(R.color.lesnik_green)
val LesnikIndicator: Color
    @Composable get() = colorResource(R.color.lesnik_indicator)
val LesnikUnselected: Color
    @Composable get() = colorResource(R.color.lesnik_unselected)

@Composable
fun AppBottomBar(
    items: List<BottomNavItem>,
    pagerState: PagerState,
    coroutineScope: CoroutineScope,
    useMainStyle: Boolean = false
) {
    Column(if (useMainStyle) Modifier.background(Leaf).navigationBarsPadding() else Modifier) {
        if (useMainStyle) HorizontalDivider(color = ProfileBorder)
        NavigationBar(
            modifier = if (useMainStyle) Modifier.padding(horizontal = 16.dp).height(63.dp) else Modifier,
            containerColor = if (useMainStyle) Leaf else LesnikBarBg,
            windowInsets = if (useMainStyle) WindowInsets(0, 0, 0, 0) else NavigationBarDefaults.windowInsets
        ) {
            items.forEachIndexed { index, item ->
                val selected = pagerState.currentPage == index
                val titleText = stringResource(item.title)
                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        if (!selected) {
                            coroutineScope.launch { pagerState.animateScrollToPage(index) }
                        }
                    },
                    icon = {
                        if (item.iconRes != null && (selected || item.icon == null)) {
                            Icon(
                                painter = painterResource(item.iconRes),
                                contentDescription = titleText,
                                modifier = Modifier.size(23.dp),
                                tint = if (item.icon == null) LocalContentColor.current else Color.Unspecified
                            )
                        } else {
                            Icon(
                                imageVector = requireNotNull(item.icon),
                                contentDescription = titleText
                            )
                        }
                    },
                    label = {
                        if (useMainStyle) {
                            Text(
                                text = titleText,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                letterSpacing = 0.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                        } else {
                            Text(text = titleText)
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = if (useMainStyle) Pine else LesnikGreen,
                        selectedTextColor = if (useMainStyle) Pine else LesnikGreen,
                        indicatorColor = if (useMainStyle) LightPine else LesnikIndicator,
                        unselectedIconColor = if (useMainStyle) MutedInk else LesnikUnselected,
                        unselectedTextColor = if (useMainStyle) MutedInk else LesnikUnselected
                    )
                )
            }
        }
    }
}