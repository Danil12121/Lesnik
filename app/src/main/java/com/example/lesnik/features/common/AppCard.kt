package com.example.lesnik.features.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.ui.theme.LesnikBorder
import com.example.lesnik.ui.theme.LesnikCardBg
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikSandBadge
import com.example.lesnik.ui.theme.LesnikTextPrimary
import com.example.lesnik.ui.theme.LesnikTextSecondary

@Composable
fun AppCard(
    useDarkBadge: Boolean,
    meta: String,
    title: String,
    description: String,
    actionText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    titleFontSize: Dp = dimensionResource(R.dimen.font_size_18),
    badgeWidth: Dp = dimensionResource(R.dimen.card_badge_width),
    badgeVerticalPadding: Dp = dimensionResource(R.dimen.spacing_14),
    badgeContent: @Composable ColumnScope.() -> Unit
) {
    val badgeBg = if (useDarkBadge) LesnikGreen else LesnikSandBadge

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_card)),
        color = LesnikCardBg,
        border = BorderStroke(dimensionResource(R.dimen.border_width), LesnikBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
        ) {
            Column(
                modifier = Modifier
                    .width(badgeWidth)
                    .fillMaxHeight()
                    .background(badgeBg)
                    .padding(
                        vertical = badgeVerticalPadding,
                        horizontal = dimensionResource(R.dimen.spacing_8)
                    ),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                badgeContent()
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        horizontal = dimensionResource(R.dimen.spacing_14),
                        vertical = dimensionResource(R.dimen.spacing_14)
                    ),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_5))
            ) {
                Text(
                    text = meta,
                    fontSize = dimensionResource(R.dimen.font_size_12).value.sp,
                    color = LesnikTextSecondary
                )
                Text(
                    text = title,
                    fontSize = titleFontSize.value.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Medium,
                    color = LesnikTextPrimary
                )
                Text(
                    text = description,
                    fontSize = dimensionResource(R.dimen.font_size_12).value.sp,
                    color = LesnikTextSecondary
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_2)))
                Text(
                    text = actionText,
                    fontSize = dimensionResource(R.dimen.font_size_13).value.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = LesnikGreen
                )
            }
        }
    }
}
