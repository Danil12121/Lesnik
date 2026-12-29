package com.example.lesnik.features.preyList

import androidx.annotation.StringRes
import com.example.lesnik.R

enum class PreyCategory(val titleRes: Int) {
    ALL(R.string.category_all),
    HOOFED(R.string.category_hoofed),
    UPLAND(R.string.category_upland),
    WATERFOWL(R.string.category_waterfowl),
    FUR(R.string.category_fur)
}
