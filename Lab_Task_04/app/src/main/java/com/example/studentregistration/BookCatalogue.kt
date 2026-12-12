package com.example.studentregistration

// =====================================================
// 1. BOOK DATA MODEL
// =====================================================

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val category: String,
    val year: Int
)

// =====================================================
// 2. SAMPLE BOOK COLLECTION
// =====================================================

val sampleBooks = listOf(
    Book(1, "Kotlin Basics", "Sara Malik", "Programming", 2021),
    Book(2, "Database Design", "Omar Farooq", "Databases", 2019),
    Book(3, "Network Fundamentals", "Hina Aslam", "Networks", 2020),
    Book(4, "Android with Compose", "Danish Ali", "Programming", 2024),
    Book(5, "SQL in Practice", "Sana Javed", "Databases", 2022),
    Book(6, "Clean Code Habits", "Kamran Shah", "Programming", 2018),
    Book(7, "Routing and Switching", "Ayesha Khan", "Networks", 2017),
    Book(8, "Data Structures", "Imran Haider", "Programming", 2020),
    Book(9, "NoSQL Databases", "Rabia Noor", "Databases", 2023),
    Book(10, "Wireless Networks", "Faisal Iqbal", "Networks", 2021),
    Book(11, "Algorithms Explained", "Nadia Rehman", "Programming", 2022),
    Book(12, "Query Optimisation", "Tariq Mehmood", "Databases", 2024)
)

// =====================================================
// 3. SEARCH, FILTER AND SORT
// =====================================================

const val CATEGORY_ALL = "All"
const val SORT_TITLE = "Title A to Z"
const val SORT_NEWEST = "Newest first"

val categories = listOf(CATEGORY_ALL, "Programming", "Databases", "Networks")
val sortOptions = listOf(SORT_TITLE, SORT_NEWEST)

/** Returns the books that match the search and category, in the chosen order. */
fun filterAndSortBooks(
    books: List<Book>,
    searchText: String,
    category: String,
    sortOrder: String
): List<Book> {
    val query = searchText.trim()

    val filtered = books.filter { book ->
        val matchesSearch =
            book.title.contains(query, ignoreCase = true) ||
                    book.author.contains(query, ignoreCase = true)

        val matchesCategory =
            category == CATEGORY_ALL || book.category == category

        matchesSearch && matchesCategory
    }

    val byTitle = compareBy<Book> { it.title.lowercase() }

    return if (sortOrder == SORT_NEWEST) {
        filtered.sortedWith(compareByDescending<Book> { it.year }.then(byTitle))
    } else {
        filtered.sortedWith(byTitle)
    }
}
