package com.example.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.example.common.navigation.NavigationBind
import com.example.common.ui.LandingScreen
import io.github.xxfast.decompose.router.LocalRouterContext
import io.github.xxfast.decompose.router.RouterContext
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
internal fun App(
) {
    CompositionLocalProvider(LocalRouterContext provides koinInject<RouterContext>()) {
        LandingScreen()
    }
}
