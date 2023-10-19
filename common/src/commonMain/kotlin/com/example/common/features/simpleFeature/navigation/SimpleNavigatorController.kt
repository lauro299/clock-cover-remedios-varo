package com.example.common.features.simpleFeature.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import com.example.common.navigation.NavigatorController

public class SimpleNavigatorController(componentContext: ComponentContext) : ComponentContext by componentContext,
    NavigatorController<SimpleScreenDestination> {
    private val navigation = StackNavigation<SimpleScreenDestination>()
    private val _stack = childStack<SimpleScreenDestination, SimpleScreenDestination>(
        source = navigation,
        initialConfiguration = SimpleScreenDestination.Home,
        handleBackButton = true,
        childFactory = ::child,
        key = "SimpleRootNavigation"
    )

    public val stack: Value<ChildStack<SimpleScreenDestination, SimpleScreenDestination>> = _stack
    private fun child(
        config: SimpleScreenDestination,
        componentContext: ComponentContext
    ): SimpleScreenDestination = config

    override fun navigateTo(destination: SimpleScreenDestination) {
        navigation.push(destination)
    }

    override fun goBack() {
        navigation.pop()
    }

    override fun goTo(destination: SimpleScreenDestination) {
        navigation.bringToFront(destination)
    }
}