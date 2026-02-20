package com.example.proyect

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.application.App

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        alwaysOnTop = true,
        title = "KotlinProject",
    ) {
        MaterialExpressiveTheme {
            App()
        }
    }
}
