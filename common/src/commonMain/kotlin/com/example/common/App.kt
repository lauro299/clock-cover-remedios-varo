package com.example.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.common.navigation.NavigationBind
import org.koin.compose.koinInject

@Composable
internal fun App(navigationBind: NavigationBind = koinInject()) {
    navigationBind(Modifier)
}
