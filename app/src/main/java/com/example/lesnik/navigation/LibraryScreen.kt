package com.example.lesnik.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.example.lesnik.features.libraryCatalog.LibraryCatalogScreen
import com.example.lesnik.features.savedBooks.SavedBooksScreen

private val libraryBottomItems = listOf(
    BottomNavItem("Библиотека", Icons.AutoMirrored.Outlined.MenuBook),
    BottomNavItem("Сохранённое", Icons.Outlined.BookmarkBorder)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    onBackClick: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { libraryBottomItems.size })
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        containerColor = MyBackground,
        topBar = {
            TopAppBar(
                title = { Text("ЛЕСНИК") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MyBackground,
                    titleContentColor = LesnikGreen,
                    navigationIconContentColor = LesnikGreen
                )
            )
        },
        bottomBar = {
            AppBottomBar(
                items = libraryBottomItems,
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
                0 -> LibraryCatalogScreen()
                1 -> SavedBooksScreen()
            }
        }
    }
}