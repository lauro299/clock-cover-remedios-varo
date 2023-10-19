package com.example.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.common.navigation.NavigationBind
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
internal fun App(
    navigationBind: NavigationBind = koinInject(
        qualifier = named("SimpleRootNavigation")
    )
) {
    navigationBind(Modifier)
}
