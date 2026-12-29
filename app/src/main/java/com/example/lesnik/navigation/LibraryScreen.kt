package com.example.lesnik.navigation

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.features.common.AppBackButton
import com.example.lesnik.features.libraryCatalog.LibraryCatalogScreen
import com.example.lesnik.features.savedBooks.SavedBooksScreen
import com.example.lesnik.features.literature.*
import kotlinx.coroutines.launch
import androidx.core.content.edit

@Composable
fun LibraryScreen(onBackClick: () -> Unit, startOnSaved: Boolean = false) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("literature", Context.MODE_PRIVATE) }
    var saved by remember { mutableStateOf(prefs.getStringSet("saved", setOf("route")).orEmpty().toSet()) }
    val toggle: (String) -> Unit = { id ->
        saved = if (id in saved) saved - id else saved + id
        prefs.edit { putStringSet("saved", saved) }
    }
    var currentId by rememberSaveable { mutableStateOf<String?>(null) }
    val current = catalog.find { it.id == currentId }
    val pager = rememberPagerState(initialPage = if (startOnSaved) 1 else 0) { 2 }
    val scope = rememberCoroutineScope()
    val holder = rememberSaveableStateHolder()
    val list = rememberLazyListState()
    val selection = rememberLazyListState()
    val open: (Material) -> Unit = { currentId = it.id }
    val select: (Int) -> Unit = { target ->
        currentId = null
        scope.launch { pager.animateScrollToPage(target) }
    }
    BackHandler(current != null) { currentId = null }

    CompositionLocalProvider(LocalContentColor provides Ink, LocalTextStyle provides
        TextStyle(fontFamily = Inter, fontSize = 14.sp, lineHeight = 20.sp)) {
        Scaffold(
            containerColor = Paper, contentColor = Ink, modifier = Modifier.imePadding(),
            topBar = {
                Row(Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 8.dp)
                    .heightIn(min = if (current == null) 48.dp else 64.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    AppBackButton(
                        onClick = { if (current == null) onBackClick() else currentId = null },
                        iconRes = if (current == null) R.drawable.lit_back else R.drawable.lit_readerback
                    )
                    if (current == null) {
                        Text("ЛЕСНИК", color = Brown, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 2.sp)
                    } else {
                        Column(Modifier.weight(1f)) {
                            Text("Чтение", fontWeight = FontWeight.SemiBold)
                            Text("${current.kind.label} · ${current.topic}", style = Caption, color = Muted)
                        }
                        Bookmark(current.id in saved, { toggle(current.id) }, reader = true)
                    }
                }
            },
            bottomBar = { LibraryTabs(pager.currentPage, select) }
        ) { padding ->
            Box(Modifier.padding(padding)) {
                if (current != null) {
                    ReadingScreen(current)
                    HorizontalDivider(color = Line)
                } else {
                    holder.SaveableStateProvider("lists") {
                        HorizontalPager(pager, Modifier.fillMaxSize(), beyondViewportPageCount = 1) { page ->
                            if (page == 0) LibraryCatalogScreen(list, saved, open, toggle)
                            else SavedBooksScreen(selection, saved, open, toggle) { select(0) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LibraryTabs(active: Int, select: (Int) -> Unit) {
    Column(Modifier.background(CardBg).navigationBarsPadding()) {
        HorizontalDivider(color = Line)
        Row {
            listOf("Библиотека", "Сохранённое").forEachIndexed { index, title ->
                val selected = active == index
                Column(Modifier.weight(1f).clickable { select(index) }.padding(vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(56.dp, 28.dp).background(if (selected) Sage else Color.Transparent,
                        RoundedCornerShape(50)), contentAlignment = Alignment.Center) {
                        Icon(painterResource(if (index == 0) R.drawable.lit_library else R.drawable.lit_mark),
                            null, Modifier.size(20.dp), tint = if (selected) Green else Muted)
                    }
                    Text(title, Modifier.padding(top = 4.dp), style = Caption,
                        color = if (selected) Green else Muted,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
                }
            }
        }
    }
}
