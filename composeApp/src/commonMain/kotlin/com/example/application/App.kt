package com.example.application

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.feature.ui.HomeScreen
import com.example.feature.ui.LandingScreen
import org.koin.compose.KoinApplication
import org.koin.plugin.module.dsl.koinConfiguration

@Composable
internal fun App() {
    KoinApplication(configuration = koinConfiguration<AppKoinApplication>()) {
        MaterialTheme {
            LandingScreen()
        }
    }
}
