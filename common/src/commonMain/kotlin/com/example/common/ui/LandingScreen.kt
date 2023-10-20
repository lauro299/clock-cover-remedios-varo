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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.router.stack.replaceCurrent
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.navigation.NavigationBind
import io.github.xxfast.decompose.router.Router
import io.github.xxfast.decompose.router.content.RoutedContent
import io.github.xxfast.decompose.router.rememberRouter
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
public fun LandingScreen(
    feature1: NavigationBind = koinInject(qualifier = (named("SimpleRootNavigation"))),
    feature2: NavigationBind = koinInject(qualifier = named("SecondRootNavigation")),
) {
    val router: Router<LandingScreenDestination> =
        rememberRouter(handleBackButton = true, type = LandingScreenDestination::class) {
            listOf(LandingScreenDestination.Feature1)
        }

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
                        toFeature1 = true
                        router.replaceCurrent(LandingScreenDestination.Feature1)//.goTo(LandingScreenDestination.Feature1)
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
                        router.replaceCurrent(LandingScreenDestination.Feature2)
                    }
                )
            }
        }
    ) {
        RoutedContent(router = router) {
            when (it) {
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

@Parcelize
public sealed class LandingScreenDestination : com.example.common.navigation.ScreenDestination, Parcelable {
    public object Feature1 : LandingScreenDestination()
    public object Feature2 : LandingScreenDestination()
}