package com.example.lesnik.features.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.ui.theme.LesnikBorder
import com.example.lesnik.ui.theme.LesnikCardBg
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikTextPrimary

@Composable
fun AppFilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(integerResource(R.integer.chip_corner_percent)),
        color = if (selected) LesnikGreen else LesnikCardBg,
        border = if (selected) null else BorderStroke(dimensionResource(R.dimen.border_width), LesnikBorder),
        modifier = Modifier.clip(RoundedCornerShape(integerResource(R.integer.chip_corner_percent))).clickable(onClick = onClick)
    ) {
        Text(
            text = text,
            fontSize = dimensionResource(R.dimen.font_size_13).value.sp,
            fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
            color = if (selected) colorResource(R.color.white) else LesnikTextPrimary,
            modifier = Modifier.padding(
                horizontal = dimensionResource(R.dimen.spacing_14),
                vertical = dimensionResource(R.dimen.spacing_8)
            )
        )
    }
}
