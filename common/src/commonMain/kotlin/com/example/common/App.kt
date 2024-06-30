package com.example.common

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.common.ui.LandingScreen
import io.github.xxfast.decompose.router.LocalRouterContext
import io.github.xxfast.decompose.router.RouterContext
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
internal fun App(
    router: RouterContext = koinInject<RouterContext>(),
) {
    val windowSizeClass = calculateWindowSizeClass()
    MaterialTheme {
        Column {
            when (windowSizeClass.widthSizeClass) {
                WindowWidthSizeClass.Compact -> Text("Compact")
                WindowWidthSizeClass.Medium -> Text("Medium")
                WindowWidthSizeClass.Expanded -> Text("Expanded")
                else -> Text("Regular")
            }
            CompositionLocalProvider(LocalRouterContext provides router) {
                LandingScreen()
            }
        }
    }
}
