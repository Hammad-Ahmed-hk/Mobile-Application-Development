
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// =====================================================
// STATELESS BOOK CARD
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
                color = MaterialTheme.colorScheme.onSurfaceVariant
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
// BOOK CATALOGUE SCREEN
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
        mutableStateOf(CATEGORY_ALL)
    }

    var sortOrder by rememberSaveable {
        mutableStateOf(SORT_TITLE)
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

    val visibleBooks = remember(searchText, selectedCategory, sortOrder) {
        filterAndSortBooks(sampleBooks, searchText, selectedCategory, sortOrder)
    }

    // -----------------------------------------------
    // C. MAIN USER INTERFACE
    // -----------------------------------------------

    Scaffold { innerPadding ->

        // The header scrolls with the list, so books stay reachable in
        // landscape and while the keyboard is open.
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding(),
            contentPadding = PaddingValues(16.dp)
        ) {

            item(key = "header") {
                Column {
                    Text(
                        text = "Book Catalogue",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Explore your favourite books",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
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

                            sortOptions.forEach { option ->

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
                        text = "Showing ${visibleBooks.size} of ${sampleBooks.size}" +
                            " · Reading list: ${readingListIds.size}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            // -------------------------------------------
            // H. BOOK LIST / EMPTY STATE (R7)
            // -------------------------------------------

            if (visibleBooks.isEmpty()) {

                item(key = "empty") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "No books found!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Try changing your search or category.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                searchText = ""
                                selectedCategory = CATEGORY_ALL
                            }
                        ) {
                            Text("Clear filters")
                        }
                    }
                }

            } else {

                items(
                    items = visibleBooks,
                    key = { book -> book.id }
                ) { book ->

                    BookCard(
                        book = book,
                        isExpanded = expandedBookId == book.id,
                        isInReadingList = readingListIds.contains(book.id),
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
