package com.example.lesnik.features.common

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Forest
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.Water
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lesnik.features.preyList.PreyCategory

fun categoryIcon(category: PreyCategory): ImageVector = when (category) {
    PreyCategory.UPLAND -> Icons.Outlined.Forest
    PreyCategory.WATERFOWL -> Icons.Outlined.Water
    PreyCategory.HOOFED, PreyCategory.FUR, PreyCategory.ALL -> Icons.Outlined.Pets
}