package com.example.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.common.navigation.NavigationBind
import com.example.common.ui.LandingScreen
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
internal fun App(
) {
    LandingScreen()
}
