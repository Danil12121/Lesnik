package com.example.lesnik.features

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R

internal val Paper: Color
    @Composable get() = colorResource(R.color.lesnik_paper)
internal val Leaf: Color
    @Composable get() = colorResource(R.color.lesnik_leaf)
internal val Pine: Color
    @Composable get() = colorResource(R.color.lesnik_pine)
internal val LightPine: Color
    @Composable get() = colorResource(R.color.lesnik_light_pine)
internal val Ink: Color
    @Composable get() = colorResource(R.color.lesnik_ink)
internal val MutedInk: Color
    @Composable get() = colorResource(R.color.lesnik_muted_ink)
internal val Fiber: Color
    @Composable get() = colorResource(R.color.lesnik_fiber)
internal val ProfileBorder: Color
    @Composable get() = colorResource(R.color.lesnik_profile_border)
internal val AccountShape = RoundedCornerShape(12.dp)

@OptIn(ExperimentalTextApi::class)
internal val Inter = FontFamily(
    listOf(FontWeight.Normal, FontWeight.Medium, FontWeight.SemiBold, FontWeight.Bold).map { weight ->
        Font(
            R.font.inter,
            weight = weight,
            variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight))
        )
    }
)
internal val PtSerif = FontFamily(Font(R.font.pt_serif))

@Composable
internal fun AccountLoading() {
    Column(
        modifier = Modifier.fillMaxSize().background(Paper),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(color = Pine)
        Text(stringResource(R.string.loading_data), color = Ink, fontFamily = Inter)
    }
}

@Composable
internal fun AccountButton(
    label: String,
    onClick: () -> Unit,
    primary: Boolean = false,
    compact: Boolean = false
) {
    val modifier = Modifier.fillMaxWidth().heightIn(min = if (primary && !compact) 56.dp else 48.dp)
    val content: @Composable () -> Unit = {
        Text(
            text = label,
            fontFamily = if (compact) FontFamily.Default else Inter,
            fontSize = if (compact) 13.sp else 15.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 20.sp,
            letterSpacing = 0.sp,
            textAlign = TextAlign.Center
        )
    }
    if (primary) {
        Button(
            onClick = onClick,
            modifier = modifier,
            shape = AccountShape,
            colors = ButtonDefaults.buttonColors(containerColor = Pine, contentColor = Leaf)
        ) { content() }
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier,
            shape = AccountShape,
            border = BorderStroke(1.dp, Fiber),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Pine)
        ) { content() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AccountSheet(
    title: String,
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        containerColor = Paper,
        contentColor = Ink,
        scrimColor = Ink.copy(alpha = 0.34f),
        dragHandle = null
    ) {
        IconButton(
            onClick = onDismiss,
            modifier = Modifier.align(Alignment.End).padding(top = 6.dp, end = 16.dp).size(48.dp)
        ) {
            Icon(Icons.Default.Close, contentDescription = stringResource(R.string.action_close),
                modifier = Modifier.size(20.dp))
        }
        Column(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp)
        ) {
            Text(title, fontFamily = PtSerif, fontSize = 22.sp, lineHeight = 30.sp, letterSpacing = 0.sp)
            content()
        }
    }
}
