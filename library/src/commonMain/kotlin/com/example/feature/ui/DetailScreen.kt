package com.example.feature.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DetailScreen(
    modifier: Modifier = Modifier,
    back: () -> Unit,
) {
    Column(modifier = modifier) {
        Text(
            "Sub detail data"
        )
        Button(
            onClick = back,
            ) {
            Text("Go back")
        }
    }
}


@Composable
@Preview
fun DetailScreenPreview() {
    MaterialTheme() {
        DetailScreen(
            modifier = Modifier.fillMaxWidth(),
            back = {}
        )
    }
}