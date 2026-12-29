package com.example.lesnik.features.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikTextSecondary

@Composable
fun AppHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.app_header_brand),
            fontSize = dimensionResource(R.dimen.font_size_11).value.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = dimensionResource(R.dimen.letter_spacing_1_6).value.sp,
            color = LesnikGreen
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_6)))
        Text(
            text = title,
            fontSize = dimensionResource(R.dimen.font_size_28).value.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Medium,
            color = LesnikGreen
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_6)))
        Text(
            text = subtitle,
            fontSize = dimensionResource(R.dimen.font_size_14).value.sp,
            lineHeight = dimensionResource(R.dimen.line_height_19).value.sp,
            color = LesnikTextSecondary
        )
    }
}
