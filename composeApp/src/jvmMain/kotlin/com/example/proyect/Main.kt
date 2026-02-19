package com.example.proyect

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.application.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "KotlinProject",
    ) {
        App()
    }
}
