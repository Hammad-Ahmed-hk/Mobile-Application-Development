package com.example.myfirstapp

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyFirstAppTheme

/**
 * A campus event announcement: a square image on the left, and the title, date and
 * venue on the right.
 *
 * Structure: rounded [Surface] -> [Row] -> image + details [Column].
 * Colours and text styles come from [MaterialTheme], so the card follows light and dark theme.
 */
@Composable
fun CampusEventCard(
    title: String,
    date: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // The photo is informative, not decorative, so it gets a description.
            // For a purely decorative image, contentDescription would be null.
            Image(
                painter = painterResource(R.drawable.campus_event),
                contentDescription = stringResource(R.string.event_image_description),
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop // fill the square without stretching
            )
            // weight(1f): take the width left by the image so long text wraps
            // inside the column instead of running under the image.
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = date,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(text = venue, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Preview(name = "Normal width (360 dp)", widthDp = 360, showBackground = true)
@Composable
private fun CampusEventCardPreview() {
    MyFirstAppTheme(dynamicColor = false) {
        CampusEventCard(
            title = "Campus Technology Workshop",
            date = "Saturday, 15 November 2026",
            venue = "Department of Software Engineering, UAJK"
        )
    }
}

@Preview(name = "Narrow width (280 dp), long text", widthDp = 280, showBackground = true)
@Composable
private fun CampusEventCardNarrowPreview() {
    MyFirstAppTheme(dynamicColor = false) {
        CampusEventCard(
            title = "Annual International Campus Technology and Innovation Workshop",
            date = "Saturday, 15 November 2026",
            venue = "Department of Software Engineering, University of Azad Jammu and Kashmir"
        )
    }
}

@Preview(
    name = "Dark theme",
    widthDp = 360,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun CampusEventCardDarkPreview() {
    MyFirstAppTheme(darkTheme = true, dynamicColor = false) {
        CampusEventCard(
            title = "Campus Technology Workshop",
            date = "Saturday, 15 November 2026",
            venue = "Department of Software Engineering, UAJK"
        )
    }
}
