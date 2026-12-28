package com.example.lesnik.features.libraryCatalog

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lesnik.R
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyListState
import com.example.lesnik.features.literature.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction

@Composable
fun LibraryCatalogScreen(
    state: LazyListState, saved: Set<String>, open: (Material) -> Unit, toggle: (String) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var kind by rememberSaveable { mutableStateOf<Kind?>(null) }
    var order by rememberSaveable { mutableStateOf(Order.TITLE) }
    var expanded by remember { mutableStateOf(false) }
    val focus = LocalFocusManager.current
    val results = remember(query, kind, order) { findMaterials(query, kind, order) }

    LazyColumn(Modifier.fillMaxSize(), state, contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { ListTitle("Библиотека", "Книги и статьи о жизни в лесу") }
        item {
            Text("Поиск по библиотеке", fontWeight = FontWeight.Medium)
            BasicTextField(
                query, { query = it }, Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    .background(CardBg, Corners).border(1.dp, Line, Corners).heightIn(min = 52.dp),
                singleLine = true, textStyle = LocalTextStyle.current.copy(color = Ink),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focus.clearFocus() })
            ) { field ->
                Row(Modifier.padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(R.drawable.lit_search), null, Modifier.size(20.dp))
                    Box(Modifier.padding(start = 10.dp)) {
                        if (query.isEmpty()) Text("Название или тема", color = Muted)
                        field()
                    }
                }
            }
            Text("Например, безопасность или следы зверей", style = Caption, color = Muted)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (option in listOf(null, Kind.BOOK, Kind.ARTICLE)) {
                    val active = option == kind
                    val pill = RoundedCornerShape(50)
                    Box(Modifier.widthIn(min = 76.dp).heightIn(min = 44.dp).clip(pill)
                        .background(if (active) Green else CardBg)
                        .border(1.dp, if (active) Green else Line, pill)
                        .clickable { kind = option; focus.clearFocus() }.padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center) {
                        Text(option?.plural ?: "Все", color = if (active) CardBg else Muted,
                            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal)
                    }
                }
            }
        }
        item {
            Box {
                Row(Modifier.width(230.dp).heightIn(min = 48.dp).clip(Corners).background(CardBg)
                    .border(1.dp, Line, Corners).clickable { expanded = true }.padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.SwapVert, null, tint = Green)
                    Text(order.label, Modifier.padding(start = 4.dp), fontWeight = FontWeight.SemiBold)
                }
                DropdownMenu(expanded, { expanded = false }, containerColor = CardBg) {
                    Order.entries.forEach {
                        DropdownMenuItem(text = { Text(it.label, color = Ink) }, onClick = {
                            order = it
                            expanded = false
                        })
                    }
                }
            }
        }
        item { ListCount(if (query.isBlank()) kind?.plural ?: "Все материалы" else "Результаты поиска", results.size) }
        if (results.isEmpty()) item {
            Text("Ничего не найдено. Измените запрос или выберите «Все».", color = Muted)
        }
        items(results, key = { it.id }) { item ->
            MaterialCard(item, item.id in saved, { focus.clearFocus(); open(item) }, { toggle(item.id) })
        }
    }
}
