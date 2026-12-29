package com.example.lesnik.features.preyList

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.features.MockData
import com.example.lesnik.features.common.AppBackButton
import com.example.lesnik.hunting.Animal
import com.example.lesnik.hunting.HuntingArea
import com.example.lesnik.hunting.HuntingMap
import com.example.lesnik.hunting.Vertex

@Composable
fun PreyDetailScreen(
    preyId: Int,
    onBackClick: () -> Unit,
    onOpenLibrary: () -> Unit
) {
    val preyItem = remember(preyId) {
        MockData.preyList.find { it.id == preyId } ?: MockData.preyList.first()
    }

    val (descRes, locationRes) = remember(preyId) {
        getPreyDetailsRes(preyId)
    }

    val sampleArea = remember {
        HuntingArea(
            id = 2,
            name = "Охотхозяйство «Селигер»",
            area = 12400,
            distance = 15,
            contact = "area2@example.org",
            boundary = listOf(
                Vertex(57.25, 32.86),
                Vertex(57.33, 33.14),
                Vertex(57.25, 33.37),
                Vertex(57.12, 33.32),
                Vertex(57.08, 33.02),
                Vertex(57.14, 32.78)
            ),
            animals = listOf(
                Animal("Лось", "Копытные", "1 окт – 31 дек", true),
                Animal("Кабан", "Копытные", "1 июн – 28 фев", true),
                Animal("Глухарь", "Боровая", "1 сен – 30 ноя", true),
                Animal("Кряква", "Водоплавающие", "1 сен – 30 ноя", false)
            )
        )
    }

    val backgroundColor = colorResource(R.color.background)
    val textColor = colorResource(R.color.text_main)
    val secondaryTextColor = colorResource(R.color.text_secondary)
    val forestColor = colorResource(R.color.forest)
    val cardColor = colorResource(R.color.card)
    val borderColor = colorResource(R.color.border)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onBackClick)
                .padding(vertical = 4.dp)
        ) {
            AppBackButton(onClick = onBackClick)
            Text(
                text = stringResource(R.string.action_back),
                fontSize = 17.sp,
                color = textColor
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = preyItem.name,
                fontFamily = FontFamily.Serif,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 38.sp,
                color = textColor
            )

            Text(
                text = stringResource(descRes),
                fontSize = 16.sp,
                lineHeight = 22.sp,
                color = textColor
            )

            Text(
                text = stringResource(locationRes),
                fontSize = 14.sp,
                color = secondaryTextColor
            )

            Spacer(modifier = Modifier.height(4.dp))

            HuntingMap(
                areas = listOf(sampleArea),
                selectedArea = sampleArea,
                compact = true,
                onSelect = {}
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = onOpenLibrary,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = cardColor,
                contentColor = forestColor
            ),
            border = BorderStroke(1.dp, borderColor)
        ) {
            Text(
                text = stringResource(R.string.to_literature),
                color = forestColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
        }
    }
}

private fun getPreyDetailsRes(preyId: Int): Pair<Int, Int> {
    return when (preyId) {
        1 -> Pair(R.string.prey_desc_capercaillie, R.string.prey_location_capercaillie)
        2 -> Pair(R.string.prey_desc_boar, R.string.prey_location_boar)
        3 -> Pair(R.string.prey_desc_moose, R.string.prey_location_moose)
        4 -> Pair(R.string.prey_desc_roe_deer, R.string.prey_location_roe_deer)
        5 -> Pair(R.string.prey_desc_mallard, R.string.prey_location_mallard)
        6 -> Pair(R.string.prey_desc_hare, R.string.prey_location_hare)
        7 -> Pair(R.string.prey_desc_black_grouse, R.string.prey_location_black_grouse)
        8 -> Pair(R.string.prey_desc_fox, R.string.prey_location_fox)
        else -> Pair(R.string.prey_desc_moose, R.string.prey_location_moose)
    }
}
