package com.example.common.features.secondFeature.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import com.example.common.navigation.NavigatorController

public class SecondNavigatorController(componentContext: ComponentContext) : ComponentContext by componentContext,
    NavigatorController<SecondScreenDestination> {
    private val navigation = StackNavigation<SecondScreenDestination>()
    private val _stack = childStack<SecondScreenDestination, SecondScreenDestination>(
        source = navigation,
        initialConfiguration = SecondScreenDestination.Home,
        handleBackButton = true,
        childFactory = ::child,
        key = "SecondRootNavigation"
    )

    public val stack: Value<ChildStack<SecondScreenDestination, SecondScreenDestination>> = _stack
    private fun child(
        config: SecondScreenDestination,
        componentContext: ComponentContext
    ): SecondScreenDestination = config

    override fun navigateTo(destination: SecondScreenDestination) {
        navigation.push(destination)
    }

    override fun goBack() {
        navigation.pop()
    }

    override fun goTo(destination: SecondScreenDestination) {
        navigation.bringToFront(destination)
    }
}