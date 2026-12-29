package com.example.lesnik.features.preyList

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.features.common.AppCard
import com.example.lesnik.features.common.categoryIcon
import com.example.lesnik.ui.theme.LesnikGreen

@Composable
fun PreyCard(
    prey: PreyItem,
    useDarkBadge: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeContentColor = if (useDarkBadge) colorResource(R.color.white) else LesnikGreen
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

    AppCard(
        useDarkBadge = useDarkBadge,
        meta = stringResource(R.string.prey_card_info_format, seasonText, materialsText),
        title = prey.name,
        description = stringResource(R.string.regions_summary_format, prey.regionsSummary),
        actionText = stringResource(R.string.open_literature),
        onClick = onClick,
        modifier = modifier,
        titleFontSize = dimensionResource(R.dimen.font_size_19),
        badgeContent = {
            Text(
                text = stringResource(prey.category.titleRes),
                fontSize = dimensionResource(R.dimen.font_size_11).value.sp,
                color = badgeContentColor.copy(alpha = 0.85f)
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_10)))
            Icon(
                imageVector = categoryIcon(prey.category),
                contentDescription = prey.name,
                tint = badgeContentColor,
                modifier = Modifier.size(dimensionResource(R.dimen.icon_size_prey_category))
            )
        }
    )
}
