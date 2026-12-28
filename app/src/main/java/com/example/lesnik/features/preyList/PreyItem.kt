package com.example.lesnik.features.preyList

data class PreyItem(
    val id: Int,
    val name: String,
    val category: PreyCategory,
    val isSeasonOpen: Boolean,
    val materialsCount: Int,
    val regionsSummary: String
)