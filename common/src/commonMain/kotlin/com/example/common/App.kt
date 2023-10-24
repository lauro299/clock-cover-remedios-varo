package com.example.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.common.ui.LandingScreen
import io.github.xxfast.decompose.router.LocalRouterContext
import io.github.xxfast.decompose.router.RouterContext
import org.koin.compose.koinInject

@Composable
internal fun App(
    router: RouterContext = koinInject<RouterContext>(),
) {
    CompositionLocalProvider(LocalRouterContext provides router) {
        LandingScreen()
    }
}
