
package com.example.studentregistration

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
// 3. STATELESS BOOK CARD
// =====================================================

@Composable
fun BookCard(
    book: Book,
    isExpanded: Boolean,
    isInReadingList: Boolean,
    onCardClick: () -> Unit,
    onReadingListClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        ),
        onClick = onCardClick
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = book.title,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Author: ${book.author}",
                fontSize = 14.sp
            )

            Text(
                text = "Category: ${book.category}",
                fontSize = 14.sp,
                color = Color.Gray
            )

            if (isExpanded) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 10.dp)
                )

                Text(
                    text = "Publication Year: ${book.year}",
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = "Book ID: ${book.id}",
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                onClick = onReadingListClick
            ) {
                Text(
                    text = if (isInReadingList) {
                        "Remove from Reading List"
                    } else {
                        "Add to Reading List"
                    }
                )
            }
        }
    }
}

// =====================================================
// 4. BOOK CATALOGUE SCREEN
// =====================================================

@Composable
fun BookCatalogueScreen() {

    // -----------------------------------------------
    // A. SCREEN LEVEL STATE
    // -----------------------------------------------

    var searchText by rememberSaveable {
        mutableStateOf("")
    }

    var selectedCategory by rememberSaveable {
        mutableStateOf("All")
    }

    var sortOrder by rememberSaveable {
        mutableStateOf("Title A to Z")
    }

    var readingListIds by rememberSaveable {
        mutableStateOf(listOf<Int>())
    }

    var expandedBookId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    var sortMenuExpanded by remember {
        mutableStateOf(false)
    }

    // -----------------------------------------------
    // B. DERIVE VISIBLE BOOKS
    // -----------------------------------------------

    val visibleBooks = remember(
        searchText,
        selectedCategory,
        sortOrder
    ) {

        val query = searchText.trim()

        val filteredBooks = sampleBooks.filter { book ->

            val matchesSearch =
                book.title.contains(query, ignoreCase = true) ||
                        book.author.contains(query, ignoreCase = true)

            val matchesCategory =
                selectedCategory == "All" ||
                        book.category == selectedCategory

            matchesSearch && matchesCategory
        }

        when (sortOrder) {

            "Newest first" -> {
                filteredBooks.sortedWith(
                    compareByDescending<Book> { it.year }
                        .thenBy { it.title.lowercase() }
                )
            }

            else -> {
                filteredBooks.sortedBy {
                    it.title.lowercase()
                }
            }
        }
    }

    // -----------------------------------------------
    // C. MAIN USER INTERFACE
    // -----------------------------------------------

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Book Catalogue",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Explore your favourite books",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // -------------------------------------------
        // D. SEARCH FIELD (R2)
        // -------------------------------------------

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Search by title or author")
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // -------------------------------------------
        // E. CATEGORY FILTERS (R3)
        // -------------------------------------------

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            val categories = listOf(
                "All",
                "Programming",
                "Databases",
                "Networks"
            )

            categories.forEach { category ->

                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                    },
                    label = {
                        Text(category)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // -------------------------------------------
        // F. SORT CONTROL (R4)
        // -------------------------------------------

        Box {

            TextButton(
                onClick = {
                    sortMenuExpanded = true
                }
            ) {
                Text("Sort: $sortOrder")
            }

            DropdownMenu(
                expanded = sortMenuExpanded,
                onDismissRequest = {
                    sortMenuExpanded = false
                }
            ) {

                listOf(
                    "Title A to Z",
                    "Newest first"
                ).forEach { option ->

                    DropdownMenuItem(
                        text = {
                            Text(option)
                        },
                        onClick = {
                            sortOrder = option
                            sortMenuExpanded = false
                        }
                    )
                }
            }
        }

        // -------------------------------------------
        // G. RESULT COUNT (R6)
        // -------------------------------------------

        Text(
            text = "Showing ${visibleBooks.size} of 12 · Reading list: ${readingListIds.size}",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(10.dp))

        // -------------------------------------------
        // H. BOOK LIST / EMPTY STATE (R7)
        // -------------------------------------------

        if (visibleBooks.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
            ) {

                Text(
                    text = "No books found!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Try changing your search or category.",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        searchText = ""
                        selectedCategory = "All"
                    }
                ) {
                    Text("Clear filters")
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {

                items(
                    items = visibleBooks,
                    key = { book -> book.id }
                ) { book ->

                    BookCard(
                        book = book,

                        isExpanded = expandedBookId == book.id,

                        isInReadingList =
                            readingListIds.contains(book.id),

                        onCardClick = {
                            expandedBookId =
                                if (expandedBookId == book.id) {
                                    null
                                } else {
                                    book.id
                                }
                        },

                        onReadingListClick = {

                            readingListIds =
                                if (readingListIds.contains(book.id)) {
                                    readingListIds - book.id
                                } else {
                                    readingListIds + book.id
                                }
                        }
                    )
                }
            }
        }
    }
}