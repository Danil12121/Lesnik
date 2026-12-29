package com.example.lesnik.features.preyList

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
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
import com.example.lesnik.features.common.categoryIcon
import com.example.lesnik.ui.theme.LesnikBorder
import com.example.lesnik.ui.theme.LesnikCardBg
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikSandBadge
import com.example.lesnik.ui.theme.LesnikTextPrimary
import com.example.lesnik.ui.theme.LesnikTextSecondary

@Composable
fun PreyCard(
    prey: PreyItem,
    useDarkBadge: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeBg = if (useDarkBadge) LesnikGreen else LesnikSandBadge
    val badgeContent = if (useDarkBadge) colorResource(R.color.white) else LesnikGreen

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
                    .width(dimensionResource(R.dimen.card_badge_width_prey))
                    .fillMaxHeight()
                    .background(badgeBg)
                    .padding(
                        vertical = dimensionResource(R.dimen.spacing_12),
                        horizontal = dimensionResource(R.dimen.spacing_8)
                    ),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(prey.category.titleRes),
                    fontSize = dimensionResource(R.dimen.font_size_11).value.sp,
                    color = badgeContent.copy(alpha = 0.85f)
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_10)))
                Icon(
                    imageVector = categoryIcon(prey.category),
                    contentDescription = prey.name,
                    tint = badgeContent,
                    modifier = Modifier.size(dimensionResource(R.dimen.icon_size_prey_category))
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
                val seasonText = if (prey.isSeasonOpen) {
                    stringResource(R.string.season_open)
                } else {
                    stringResource(R.string.season_closed)
                }
                val materialsText = pluralStringResource(
                    R.plurals.materials_count,
                    prey.materialsCount,
                    prey.materialsCount
                )
                Text(
                    text = stringResource(R.string.prey_card_info_format, seasonText, materialsText),
                    fontSize = dimensionResource(R.dimen.font_size_12).value.sp,
                    color = LesnikTextSecondary
                )
                Text(
                    text = prey.name,
                    fontSize = dimensionResource(R.dimen.font_size_19).value.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Medium,
                    color = LesnikTextPrimary
                )
                Text(
                    text = stringResource(R.string.regions_summary_format, prey.regionsSummary),
                    fontSize = dimensionResource(R.dimen.font_size_12).value.sp,
                    color = LesnikTextSecondary
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_2)))
                Text(
                    text = stringResource(R.string.open_literature),
                    fontSize = dimensionResource(R.dimen.font_size_13).value.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = LesnikGreen
                )
            }
        }
    }
}
