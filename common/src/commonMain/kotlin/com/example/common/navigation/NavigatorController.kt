package com.example.common.navigation

public interface NavigatorController<T : ScreenDestination> {
    public fun navigateTo(destination: T)
    public fun goBack()
    public fun goTo(destination: T)
}

