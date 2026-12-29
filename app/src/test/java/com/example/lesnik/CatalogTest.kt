package com.example.lesnik

import com.example.lesnik.features.literature.*
import org.junit.Assert.*
import org.junit.Test

class CatalogTest {
    @Test fun allCardsOpenDistinctMaterialsWithChapters() {
        assertEquals(4, catalog.map { it.id }.toSet().size)
        catalog.forEach { item ->
            assertTrue(item.chapters.size >= 2)
            assertTrue(item.chapters.all { it.title.isNotBlank() && it.text.isNotBlank() })
        }
    }

    @Test fun searchMatchesTitleCoverAndTopic() {
        for (term in listOf(" ВЫХОДОМ ", "тихий путь", "безопасность")) {
            assertEquals("route", findMaterials(term, Kind.ARTICLE, Order.TITLE).single().id)
        }
        assertTrue(findMaterials("безопасность", Kind.BOOK, Order.TITLE).isEmpty())
    }

    @Test fun filtersAndSorts() {
        assertEquals(listOf("journal", "map"), findMaterials("", Kind.BOOK, Order.TITLE).map { it.id })
        assertEquals(listOf(6, 8, 30, 45), findMaterials("", null, Order.TIME).map { it.minutes })
    }
}
