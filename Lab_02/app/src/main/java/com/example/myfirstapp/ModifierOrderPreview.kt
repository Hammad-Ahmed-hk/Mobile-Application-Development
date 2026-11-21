package com.example.myfirstapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Shows that the order of modifiers matters. Modifiers apply in the order written,
 * from the outside inwards:
 *  - background then padding: the grey area also covers the padding (bigger block);
 *  - padding then background: the grey area hugs the text, the padding stays transparent.
 */
@Preview(name = "Modifier order", showBackground = true)
@Composable
private fun ModifierOrderPreview() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Campus Events (background, then padding)",
            modifier = Modifier
                .background(Color.LightGray)
                .padding(16.dp)
        )
        Text(
            text = "Campus Events (padding, then background)",
            modifier = Modifier
                .padding(16.dp)
                .background(Color.LightGray)
        )
    }
}
