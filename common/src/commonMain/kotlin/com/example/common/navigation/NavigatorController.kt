package com.example.common.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

public interface NavigatorController<T : ScreenDestination> {
    public fun navigateTo(destination: T)
    public fun goBack()
    public fun goTo(destination: T)
}

public interface ScreenDestination

public interface NavigationBind{
    @Composable
    public operator fun invoke(modifier: Modifier)
}