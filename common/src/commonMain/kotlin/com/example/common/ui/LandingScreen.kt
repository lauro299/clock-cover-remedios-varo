package com.example.common.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.Children
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.animation.plus
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.animation.scale
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.jetbrains.subscribeAsState
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.router.stack.replaceAll
import com.arkivanov.decompose.router.stack.replaceCurrent
import com.arkivanov.decompose.value.Value
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.NavigatorController
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf
import org.koin.core.qualifier.named

@Composable
public fun LandingScreen(
    componentContext: ComponentContext = koinInject(),
    nav: LandingNavigatorController = LandingNavigatorController(componentContext),
    feature1: NavigationBind = koinInject(qualifier = named("SimpleRootNavigation")),
    feature2: NavigationBind = koinInject(qualifier = named("SecondRootNavigation")) { parametersOf(componentContext) },
) {
    val stack by nav.stack.subscribeAsState()
    //var feature by remember { mutableStateOf(feature1) }
    var toFeature1 by rememberSaveable { mutableStateOf(true) }
    Scaffold(
        bottomBar = {
            BottomAppBar {
                NavigationBarItem(
                    icon = {
                        Icon(Icons.Filled.Home, contentDescription = "Home")
                    },
                    label = { Text("Feature 1") },
                    selected = toFeature1,
                    onClick = {
                        //feature = feature1
                        toFeature1 = true
                        nav.goTo(LandingScreenDestination.Feature1)
                    }
                )
                NavigationBarItem(
                    icon = {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    },
                    label = { Text("Feature 2") },
                    selected = !toFeature1,
                    onClick = {
                        toFeature1 = false
                        //feature = feature2
                        nav.goTo(LandingScreenDestination.Feature2)
                    }
                )
            }
        }
    ) {
        Children(
            stack = stack,
            modifier = Modifier.fillMaxSize(),
            animation = stackAnimation(fade() + scale())
        ) {
            when (it.instance) {
                LandingScreenDestination.Feature1 -> {
                    feature1(modifier = Modifier.fillMaxSize())
                }
                LandingScreenDestination.Feature2 -> {
                    feature2(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

public class LandingNavigatorController(componentContext: ComponentContext) : ComponentContext by componentContext,
    NavigatorController<LandingScreenDestination> {
    private val navigation = StackNavigation<LandingScreenDestination>()
    private val _stack = childStack<LandingScreenDestination, LandingScreenDestination>(
        source = navigation,
        initialConfiguration = LandingScreenDestination.Feature1,
        childFactory = ::child,
        key = "LandingRootNavigation"
    )

    public val stack: Value<ChildStack<LandingScreenDestination, LandingScreenDestination>> = _stack

    private fun child(
        config: LandingScreenDestination,
        componentContext: ComponentContext
    ): LandingScreenDestination = config

    override fun navigateTo(destination: LandingScreenDestination) {
        navigation.push(destination)
    }

    override fun goBack() {
        navigation.pop()
    }

    override fun goTo(destination: LandingScreenDestination) {
        navigation.replaceCurrent(destination)
    }
}

@Parcelize
public sealed class LandingScreenDestination : com.example.common.navigation.ScreenDestination, Parcelable {
    public object Feature1 : LandingScreenDestination()
    public object Feature2 : LandingScreenDestination()
}