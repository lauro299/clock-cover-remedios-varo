package com.example.application

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.example.application.ui.LandingScreen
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
