package com.example.lesnik.features.regionsList

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.features.common.AppCard
import com.example.lesnik.ui.theme.LesnikTextPrimary

@Composable
fun RegionCard(
    region: RegionItem,
    useDarkBadge: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeTextColor = if (useDarkBadge) colorResource(R.color.white) else LesnikTextPrimary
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

    AppCard(
        useDarkBadge = useDarkBadge,
        meta = stringResource(R.string.prey_card_info_format, groundsText, seasonText),
        title = region.name,
        description = stringResource(R.string.prey_summary_format, region.preySummary),
        actionText = stringResource(R.string.open_grounds_map),
        onClick = onClick,
        modifier = modifier,
        titleFontSize = dimensionResource(R.dimen.font_size_18),
        badgeContent = {
            Text(
                text = region.code,
                fontSize = dimensionResource(R.dimen.font_size_28).value.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium,
                color = badgeTextColor
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_2)))
            Text(
                text = region.federalDistrict,
                fontSize = dimensionResource(R.dimen.font_size_11).value.sp,
                letterSpacing = dimensionResource(R.dimen.letter_spacing_0_8).value.sp,
                color = badgeTextColor.copy(alpha = 0.8f)
            )
        }
    )
}
