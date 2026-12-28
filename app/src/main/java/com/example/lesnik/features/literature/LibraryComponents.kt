package com.example.lesnik.features.literature

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.TextStyle

val Paper = Color(0xFFF5F1E8)
val CardBg = Color(0xFFFFFCF6)
val Green = Color(0xFF354D3D)
val Ink = Color(0xFF302B24)
val Muted = Color(0xFF716A5F)
val Line = Color(0xFFD5CEBF)
val Sand = Color(0xFFEBDFCE)
val Brown = Color(0xFF78543B)
val Sage = Color(0xFFE4EADF)
val Corners = RoundedCornerShape(12.dp)
val Serif = FontFamily(Font(R.font.pt_serif))
val Inter = FontFamily(
    Font(R.font.inter_400), Font(R.font.inter_500, FontWeight.Medium),
    Font(R.font.inter_600, FontWeight.SemiBold)
)
val Heading = TextStyle(fontFamily = Serif, fontSize = 28.sp, lineHeight = 36.sp)
val Caption = TextStyle(fontFamily = Inter, fontSize = 12.sp, lineHeight = 18.sp)

@Composable
fun ListTitle(title: String, subtitle: String) {
    Text(title, style = Heading)
    Text(subtitle, Modifier.padding(top = 8.dp), color = Muted)
}

@Composable
fun ListCount(label: String, count: Int) {
    val noun = when (count) {
        1 -> "материал"
        in 2..4 -> "материала"
        else -> "материалов"
    }
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = Caption)
        Text("$count $noun", style = Caption)
    }
}

@Composable
fun Bookmark(saved: Boolean, toggle: () -> Unit, reader: Boolean = false, tracks: Boolean = false) {
    val icon = when {
        saved && reader -> R.drawable.lit_readermark
        saved -> R.drawable.lit_saved
        tracks -> R.drawable.lit_card
        else -> R.drawable.lit_empty
    }
    IconButton(onClick = toggle) {
        Image(painterResource(icon), if (saved) "Убрать из сохранённого" else "Сохранить", Modifier.size(44.dp))
    }
}

@Composable
fun MaterialCard(item: Material, saved: Boolean, open: () -> Unit, toggle: () -> Unit) {
    val article = item.kind == Kind.ARTICLE
    val coverInk = if (article) CardBg else Brown
    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min).heightIn(min = 160.dp)
        .clip(Corners).background(CardBg).border(1.dp, Line, Corners).clickable(onClick = open)) {
        Column(Modifier.width(97.dp).fillMaxHeight().background(if (article) Green else Sand)
            .padding(horizontal = 12.dp, vertical = 16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Text(item.coverLines, fontFamily = Serif, fontSize = 20.sp, lineHeight = 25.sp, color = coverInk)
            HorizontalDivider(color = coverInk.copy(alpha = .55f))
        }
        Column(Modifier.weight(1f).padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("${item.kind.label} · ${item.duration}", Modifier.weight(1f), style = Caption, color = Muted)
                Bookmark(saved, toggle, tracks = item.id == "tracks")
            }
            Text(item.title, fontFamily = Serif, fontSize = 16.sp, lineHeight = 23.sp)
            Text(item.author, Modifier.padding(top = 4.dp), fontSize = 11.sp, lineHeight = 17.sp, color = Muted)
        }
    }
}
