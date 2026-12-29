package com.example.lesnik.features.regionsList

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R

@Composable
fun RegionsListScreen(onOpenHunting: () -> Unit) {
    val green = colorResource(R.color.hunting_forest)
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text(stringResource(R.string.hunting_open_map), fontFamily = FontFamily.Serif,
            fontSize = 27.sp, lineHeight = 32.sp, color = green)
        Surface(onClick = onOpenHunting, modifier = Modifier.fillMaxWidth(),
            color = colorResource(R.color.hunting_card), shape = RoundedCornerShape(16.dp),
            tonalElevation = 2.dp) {
            Row(Modifier.padding(20.dp)) {
                Text(stringResource(R.string.hunting_region_name), Modifier.weight(1f),
                    fontSize = 21.sp, color = green)
                Text("→", fontSize = 22.sp, color = green)
            }
        }
    }
}
