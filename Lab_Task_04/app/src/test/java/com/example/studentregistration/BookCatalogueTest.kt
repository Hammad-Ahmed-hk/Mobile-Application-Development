package com.example.studentregistration

import org.junit.Assert.assertEquals
import org.junit.Test

class BookCatalogueTest {

    private fun ids(
        search: String = "",
        category: String = CATEGORY_ALL,
        sort: String = SORT_TITLE
    ) = filterAndSortBooks(sampleBooks, search, category, sort).map { it.id }

    @Test
    fun defaultOrderIsByTitle() {
        assertEquals(listOf(11, 4, 6, 8, 2, 1, 3, 9, 12, 7, 5, 10), ids())
    }

    @Test
    fun newestFirstBreaksTiesByTitle() {
        assertEquals(listOf(4, 12, 9, 11, 5, 1, 10, 8, 3, 2, 6, 7), ids(sort = SORT_NEWEST))
    }

    @Test
    fun searchIgnoresCaseAndOuterSpaces() {
        assertEquals(listOf(8, 2, 9), ids(search = "  DaTa "))
    }

    @Test
    fun searchMatchesAuthor() {
        assertEquals(listOf(7), ids(search = "ayesha"))
    }

    @Test
    fun categoryCombinesWithSearch() {
        assertEquals(listOf(7), ids(search = "an", category = "Networks"))
    }

    @Test
    fun categoryCounts() {
        assertEquals(5, ids(category = "Programming").size)
        assertEquals(4, ids(category = "Databases").size)
        assertEquals(3, ids(category = "Networks").size)
    }

    @Test
    fun noMatchGivesEmptyList() {
        assertEquals(emptyList<Int>(), ids(search = "zz"))
    }
}
