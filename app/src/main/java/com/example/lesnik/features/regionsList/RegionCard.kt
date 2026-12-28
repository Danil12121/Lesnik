package com.example.lesnik.features.regionsList

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.ui.theme.LesnikBorder
import com.example.lesnik.ui.theme.LesnikCardBg
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikSandBadge
import com.example.lesnik.ui.theme.LesnikTextPrimary
import com.example.lesnik.ui.theme.LesnikTextSecondary

@Composable
fun RegionCard(
    region: RegionItem,
    useDarkBadge: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeBg = if (useDarkBadge) LesnikGreen else LesnikSandBadge
    val badgeText = if (useDarkBadge) colorResource(R.color.white) else LesnikTextPrimary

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
                    .width(dimensionResource(R.dimen.card_badge_width_region))
                    .fillMaxHeight()
                    .background(badgeBg)
                    .padding(
                        vertical = dimensionResource(R.dimen.spacing_20),
                        horizontal = dimensionResource(R.dimen.spacing_8)
                    ),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = region.code,
                    fontSize = dimensionResource(R.dimen.font_size_28).value.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Medium,
                    color = badgeText
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_2)))
                Text(
                    text = region.federalDistrict,
                    fontSize = dimensionResource(R.dimen.font_size_11).value.sp,
                    letterSpacing = dimensionResource(R.dimen.letter_spacing_0_8).value.sp,
                    color = badgeText.copy(alpha = 0.8f)
                )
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
                val seasonText = if (region.isSeasonOpen) {
                    stringResource(R.string.season_open)
                } else {
                    stringResource(R.string.season_closed)
                }
                val groundsText = pluralStringResource(
                    R.plurals.grounds_count,
                    region.groundsCount,
                    region.groundsCount
                )
                Text(
                    text = stringResource(R.string.prey_card_info_format, groundsText, seasonText),
                    fontSize = dimensionResource(R.dimen.font_size_12).value.sp,
                    color = LesnikTextSecondary
                )
                Text(
                    text = region.name,
                    fontSize = dimensionResource(R.dimen.font_size_18).value.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Medium,
                    color = LesnikTextPrimary
                )
                Text(
                    text = stringResource(R.string.prey_summary_format, region.preySummary),
                    fontSize = dimensionResource(R.dimen.font_size_12).value.sp,
                    color = LesnikTextSecondary
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_2)))
                Text(
                    text = stringResource(R.string.open_grounds_map),
                    fontSize = dimensionResource(R.dimen.font_size_13).value.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = LesnikGreen
                )
            }
        }
    }
}
