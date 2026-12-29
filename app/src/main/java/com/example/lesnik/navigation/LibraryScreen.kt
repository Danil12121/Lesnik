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
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.stringResource
import com.example.lesnik.R
import com.example.lesnik.features.libraryCatalog.LibraryCatalogScreen
import com.example.lesnik.features.savedBooks.SavedBooksScreen
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.MyBackground

private val libraryBottomItems = listOf(
    BottomNavItem(R.string.library_title, Icons.AutoMirrored.Outlined.MenuBook),
    BottomNavItem(R.string.library_saved, Icons.Outlined.BookmarkBorder)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    onBackClick: () -> Unit,
    startOnSaved: Boolean = false
) {
    val pagerState = rememberPagerState(
        initialPage = if (startOnSaved) 1 else 0,
        pageCount = { libraryBottomItems.size }
    )
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        containerColor = MyBackground,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.brand_name)) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.action_back)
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
            beyondViewportPageCount = integerResource(R.integer.pager_beyond_viewport_count)
        ) { page ->
            when (page) {
                0 -> LibraryCatalogScreen()
                1 -> SavedBooksScreen()
            }
        }
    }
}