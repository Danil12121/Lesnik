package com.example.lesnik.features.regionsList

data class RegionItem(
    val id: Int,
    val code: String,
    val federalDistrict: String,
    val name: String,
    val groundsCount: Int,
    val isSeasonOpen: Boolean,
    val isNearby: Boolean,
    val hasPublicGrounds: Boolean,
    val preySummary: String
)