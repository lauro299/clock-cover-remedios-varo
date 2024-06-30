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
import com.example.common.features.secondFeature.navigation.SecondRootNavigationBind
import com.example.common.features.simpleFeature.navigation.SimpleRootNavigationBind
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.navigationContent
import io.github.xxfast.decompose.router.stack.RoutedContent
import io.github.xxfast.decompose.router.stack.Router
import io.github.xxfast.decompose.router.stack.rememberRouter
import kotlinx.serialization.Serializable
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
public fun LandingScreen(
    //feature1: NavigationBind = koinInject(qualifier = named("SimpleRootNavigation")),
    //feature2: NavigationBind = koinInject(qualifier = named("SecondRootNavigation")),
){
    val router: Router<LandingScreenDestination> =
        rememberRouter(LandingScreenDestination::class) {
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
                    SimpleRootNavigationBind()(modifier = Modifier.fillMaxSize())
                    //feature1(modifier = Modifier.fillMaxSize())
                }

                LandingScreenDestination.Feature2 -> {
                    SecondRootNavigationBind()(modifier = Modifier.fillMaxSize())
                    //feature2(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

@Serializable
public sealed class LandingScreenDestination : com.example.common.navigation.ScreenDestination {
    @Serializable public data object Feature1 : LandingScreenDestination()
    @Serializable public data object Feature2 : LandingScreenDestination()
}