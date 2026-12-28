package com.example.lesnik.features.savedBooks

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyListState
import com.example.lesnik.features.literature.*

@Composable
fun SavedBooksScreen(
    state: LazyListState, saved: Set<String>, open: (Material) -> Unit,
    toggle: (String) -> Unit, showCatalog: () -> Unit
) {
    val selection = catalog.filter { it.id in saved }
    LazyColumn(Modifier.fillMaxSize(), state, contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { ListTitle("Сохранённое", "Нужное чтение всегда под рукой") }
        item { ListCount("Моя подборка", selection.size) }
        items(selection, key = { it.id }) { item ->
            MaterialCard(item, true, { open(item) }, { toggle(item.id) })
        }
        if (selection.isEmpty()) item { Text("Нажмите на закладку в библиотеке, чтобы добавить материал.", color = Muted) }
        item {
            Box(Modifier.fillMaxWidth().heightIn(min = 48.dp).clip(Corners).background(CardBg)
                .border(1.dp, Green, Corners).clickable(onClick = showCatalog), contentAlignment = Alignment.Center) {
                Text("Найти новые материалы", color = Green, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
