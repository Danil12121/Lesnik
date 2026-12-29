package com.example.lesnik.features.regionsList

import androidx.annotation.StringRes
import com.example.lesnik.R

enum class RegionFilter(@StringRes val titleRes: Int) {
    ALL(R.string.filter_all),
    NEARBY(R.string.filter_nearby),
    SEASON_OPEN(R.string.filter_season_open),
    PUBLIC(R.string.filter_public)
}
