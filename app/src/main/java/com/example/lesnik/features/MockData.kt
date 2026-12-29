package com.example.lesnik.features

import com.example.lesnik.features.preyList.PreyCategory
import com.example.lesnik.features.preyList.PreyItem
import com.example.lesnik.features.regionsList.RegionItem

object MockData {
    val regions = listOf(
        RegionItem(
            id = 1,
            code = "69",
            federalDistrict = "ЦФО",
            name = "Тверская область",
            groundsCount = 42,
            isSeasonOpen = true,
            isNearby = true,
            hasPublicGrounds = true,
            preySummary = "лось, косуля, кабан, утка"
        ),
        RegionItem(
            id = 2,
            code = "50",
            federalDistrict = "ЦФО",
            name = "Московская область",
            groundsCount = 38,
            isSeasonOpen = true,
            isNearby = true,
            hasPublicGrounds = false,
            preySummary = "лось, косуля, кабан, утка"
        ),
        RegionItem(
            id = 3,
            code = "37",
            federalDistrict = "ЦФО",
            name = "Ивановская область",
            groundsCount = 29,
            isSeasonOpen = true,
            isNearby = false,
            hasPublicGrounds = true,
            preySummary = "лось, кабан, глухарь, заяц"
        ),
        RegionItem(
            id = 4,
            code = "76",
            federalDistrict = "ЦФО",
            name = "Ярославская область",
            groundsCount = 34,
            isSeasonOpen = false,
            isNearby = true,
            hasPublicGrounds = true,
            preySummary = "лось, медведь, тетерев, утка"
        ),
        RegionItem(
            id = 5,
            code = "10",
            federalDistrict = "СЗФО",
            name = "Республика Карелия",
            groundsCount = 56,
            isSeasonOpen = true,
            isNearby = false,
            hasPublicGrounds = true,
            preySummary = "глухарь, тетерев, лось, медведь"
        ),
        RegionItem(
            id = 6,
            code = "66",
            federalDistrict = "УФО",
            name = "Свердловская область",
            groundsCount = 61,
            isSeasonOpen = false,
            isNearby = false,
            hasPublicGrounds = false,
            preySummary = "косуля, кабан, соболь, рябчик"
        )
    )

    val preyList = listOf(
        PreyItem(
            id = 1,
            name = "Глухарь",
            category = PreyCategory.UPLAND,
            isSeasonOpen = true,
            materialsCount = 6,
            regionsSummary = "Тверская, Карелия, Урал"
        ),
        PreyItem(
            id = 2,
            name = "Кабан",
            category = PreyCategory.HOOFED,
            isSeasonOpen = true,
            materialsCount = 8,
            regionsSummary = "Тверская, Московская, Урал"
        ),
        PreyItem(
            id = 3,
            name = "Лось",
            category = PreyCategory.HOOFED,
            isSeasonOpen = true,
            materialsCount = 9,
            regionsSummary = "Тверская, Московская, Ярославская"
        ),
        PreyItem(
            id = 4,
            name = "Косуля",
            category = PreyCategory.HOOFED,
            isSeasonOpen = false,
            materialsCount = 5,
            regionsSummary = "Тверская, Московская, Свердловская"
        ),
        PreyItem(
            id = 5,
            name = "Утка кряква",
            category = PreyCategory.WATERFOWL,
            isSeasonOpen = true,
            materialsCount = 7,
            regionsSummary = "Тверская, Московская, Ярославская"
        ),
        PreyItem(
            id = 6,
            name = "Заяц-беляк",
            category = PreyCategory.FUR,
            isSeasonOpen = false,
            materialsCount = 4,
            regionsSummary = "Ивановская, Карелия, Урал"
        ),
        PreyItem(
            id = 7,
            name = "Тетерев",
            category = PreyCategory.UPLAND,
            isSeasonOpen = true,
            materialsCount = 5,
            regionsSummary = "Ярославская, Карелия, Тверская"
        ),
        PreyItem(
            id = 8,
            name = "Лисица",
            category = PreyCategory.FUR,
            isSeasonOpen = true,
            materialsCount = 3,
            regionsSummary = "Московская, Ивановская, Урал"
        )
    )
}