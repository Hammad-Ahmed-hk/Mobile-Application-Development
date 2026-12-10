# Book Catalogue App

## Project Information

- **Project:** Book Catalogue
- **Course:** Mobile Application Development
- **University:** University of Azad Jammu and Kashmir
- **Department:** Software Engineering
- **Student:** Hammad Ahmed
- **Roll Number:** 2023-SE-01
- **Semester:** Seventh
- **Session:** 2023-27

## Project Overview

The Book Catalogue application is developed using Kotlin and Jetpack Compose. It displays a collection of 12 books and allows users to search, filter, sort, expand book details, and manage a reading list.

## Features

1. Displays 12 sample books.
2. Searches books by title or author.
3. Filters books by Programming, Databases, and Networks.
4. Sorts books alphabetically or by newest publication year.
5. Expands book cards to display publication year and book ID.
6. Adds or removes books from the reading list.
7. Displays the number of matching books and reading-list books.
8. Shows an empty state when no matching books are found.
9. Preserves screen state during device rotation.
10. Uses stable keys in LazyColumn.

## Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- LazyColumn
- Kotlin Collections
- rememberSaveable

## Screenshots

Place your screenshots inside a folder named `screenshots`.

### 1. Full Book Catalogue
![Full Catalogue](screenshots/01_full_catalogue.png)

### 2. Filtered Book Catalogue
![Filtered Catalogue](screenshots/02_filtered_catalogue.png)

### 3. Empty Search Results
![Empty State](screenshots/03_empty_state.png)

## Dry-Run Test Results

| Test | Expected Result | Actual Result |
|---|---|---|
| Count Databases books | 4 | 4 |
| Books published in 2022 or later | 5 books | 5 books |
| Any author starts with Z | false | false |
| Titles or authors containing "data" | 3 | 3 |

All four dry-run tests passed.

## Rotation Testing

The following settings were checked after rotating the emulator:

- Search text
- Selected category
- Reading list
- Sort order
- Expanded book card

All five settings remained unchanged after rotation.

## Build and Execution

The project was built successfully using Android Studio. The application launched successfully on the Android emulator.

## How to Run

1. Download or clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to finish.
4. Run the application on an emulator or Android device.

## Conclusion

The Book Catalogue application demonstrates Kotlin data classes, collection operations, state management, searchable and filterable lists, sorting, and dynamic UI development using Jetpack Compose.