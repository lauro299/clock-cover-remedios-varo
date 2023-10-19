package com.example.common.features.simpleFeature.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
public fun SettingsComponent(modifier: Modifier = Modifier, goBack: () -> Unit) {
    Column(modifier) {
        Text("Settings component")
        Button(onClick = { goBack() }) {
            Text("Go back")
        }
    }
}