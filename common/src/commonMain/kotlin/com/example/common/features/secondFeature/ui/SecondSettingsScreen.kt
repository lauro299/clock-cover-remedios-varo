package com.example.common.features.secondFeature.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
public fun SecondSettingsScreen(modifier: Modifier = Modifier, goBack: () -> Unit) {
    Column(modifier) {
        Text("Settings component 2")
        Button(onClick = { goBack() }) {
            Text("Go back")
        }
    }
}