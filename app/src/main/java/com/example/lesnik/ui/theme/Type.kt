package com.example.lesnik.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.lesnik.R

val Typography: Typography
    @Composable
    get() = Typography(
        bodyLarge = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = dimensionResource(R.dimen.font_size_16).value.sp,
            lineHeight = dimensionResource(R.dimen.line_height_24).value.sp,
            letterSpacing = dimensionResource(R.dimen.letter_spacing_0_5).value.sp
        ),
        titleLarge = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = dimensionResource(R.dimen.font_size_22).value.sp,
            lineHeight = dimensionResource(R.dimen.line_height_28).value.sp,
            letterSpacing = dimensionResource(R.dimen.letter_spacing_0).value.sp
        ),
        labelSmall = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = dimensionResource(R.dimen.font_size_11).value.sp,
            lineHeight = dimensionResource(R.dimen.line_height_16).value.sp,
            letterSpacing = dimensionResource(R.dimen.letter_spacing_0_5).value.sp
        )
    )
