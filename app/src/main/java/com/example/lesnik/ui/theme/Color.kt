package com.example.lesnik.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import com.example.lesnik.R

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val MyBackground: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.my_background)

val LesnikBarBg: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_bar_bg)

val LesnikGreen: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_green)

val LesnikIndicator: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_indicator)

val LesnikUnselected: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_unselected)

val LesnikCardBg: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_card_bg)

val LesnikBorder: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_border)

val LesnikSandBadge: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_sand_badge)

val LesnikTextPrimary: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_text_primary)

val LesnikTextSecondary: Color
    @Composable
    @ReadOnlyComposable
    get() = colorResource(R.color.lesnik_text_secondary)
