package com.example.application

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.runtime.Composable
import com.example.application.ui.LandingScreen
import org.koin.compose.KoinApplication
import org.koin.plugin.module.dsl.koinConfiguration

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun App() {
    KoinApplication(configuration = koinConfiguration<AppKoinApplication>()) {
        MaterialExpressiveTheme {
            LandingScreen()
        }
    }
}
