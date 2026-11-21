package com.example.myfirstapp

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myfirstapp.ui.theme.MyFirstAppTheme

/**
 * Title and venue of an event, stacked vertically.
 *
 * The event data comes in as parameters, so the same composable can show any event.
 * [modifier] defaults to [Modifier] so callers can add layout changes.
 */
@Composable
fun EventSummary(
    title: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Text(text = venue, style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview(name = "Workshop Summary", showBackground = true)
@Composable
private fun WorkshopSummaryPreview() {
    MyFirstAppTheme(dynamicColor = false) {
        EventSummary(
            title = "Technology Workshop",
            venue = "University of Azad Jammu and Kashmir"
        )
    }
}

@Preview(name = "Sports Summary", showBackground = true)
@Composable
private fun SportsSummaryPreview() {
    MyFirstAppTheme(dynamicColor = false) {
        EventSummary(
            title = "Annual Sports Day",
            venue = "University Sports Ground"
        )
    }
}
