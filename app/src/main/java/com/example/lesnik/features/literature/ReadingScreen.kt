package com.example.lesnik.features.literature

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import kotlinx.coroutines.launch

@Composable
fun ReadingScreen(item: Material) {
    val state = rememberLazyListState()
    val scope = rememberCoroutineScope()
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val pageHeight = maxHeight
        LazyColumn(Modifier.fillMaxSize(), state, contentPadding = PaddingValues(horizontal = 20.dp)) {
            item {
                Column(Modifier.padding(top = 20.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    Text(item.topic.uppercase(), style = Caption, color = Brown, fontWeight = FontWeight.Medium)
                    Text(item.readingTitle, style = Heading)
                    Text("${item.author} · ${item.duration}", style = Caption, color = Muted)
                    HorizontalDivider(color = Line)
                    Text(if (item.kind == Kind.BOOK) "В этой книге" else "В этой статье",
                        fontWeight = FontWeight.SemiBold)
                }
                item.chapters.forEachIndexed { index, chapter ->
                    Row(Modifier.fillMaxWidth().heightIn(min = 34.dp).clickable {
                        scope.launch { state.animateScrollToItem(index + 1) }
                    }, verticalAlignment = Alignment.CenterVertically) {
                        Text((index + 1).toString().padStart(2, '0'), Modifier.width(26.dp), color = Brown, style = Caption)
                        Text(chapter.title, Modifier.weight(1f), color = Green)
                        Image(painterResource(R.drawable.lit_down), null, Modifier.size(16.dp))
                    }
                }
            }
            itemsIndexed(item.chapters) { index, chapter ->
                val last = index == item.chapters.lastIndex
                Column(Modifier.fillMaxWidth().heightIn(min = if (last) pageHeight else 0.dp)
                    .padding(vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    Text(chapter.title, fontFamily = Serif, fontSize = 22.sp, lineHeight = 30.sp)
                    Text(chapter.text, fontFamily = Serif, fontSize = 18.sp, lineHeight = 29.sp)
                    chapter.note?.let { note ->
                        Column(Modifier.background(Brown).padding(start = 2.dp).background(Sand).padding(14.dp)) {
                            Text("Важно", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Brown)
                            Text(note, Modifier.padding(top = 6.dp))
                        }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        TextButton(onClick = { scope.launch { state.animateScrollToItem(0) } }) {
                            Text("К оглавлению", color = Green)
                        }
                        if (!last) TextButton(onClick = { scope.launch { state.animateScrollToItem(index + 2) } }) {
                            Text("Далее →", color = Green)
                        }
                    }
                }
            }
        }
    }
}
