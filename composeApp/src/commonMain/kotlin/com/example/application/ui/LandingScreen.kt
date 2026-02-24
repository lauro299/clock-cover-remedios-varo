package com.example.application.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuite
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.application.AppKoinApplication
import com.example.application.AppRoutes
import com.example.application.config
import com.example.feature.ui.FeatureLandingScreen
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.KoinApplicationPreview
import template_kmp.composeapp.generated.resources.Res
import template_kmp.composeapp.generated.resources.navigation_settings

@Composable
fun LandingScreen() {
    val backStack = rememberNavBackStack(configuration = config, AppRoutes.Home)
    var selectedNavigationIndex by rememberSaveable {
        mutableIntStateOf(0)
    }
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            item(
                selected = selectedNavigationIndex == 0,
                onClick = {
                    selectedNavigationIndex = 0
                    backStack.add(AppRoutes.Home)
                },
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Home,
                        contentDescription = "Home"
                    )
                }
            )
            item(
                selected = selectedNavigationIndex == 1,
                onClick = {
                    selectedNavigationIndex = 1
                    backStack.add(AppRoutes.Settings)
                },
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = stringResource(Res.string.navigation_settings)
                    )
                }
            )
        },
    ) {
        NavDisplay(
            modifier = Modifier.fillMaxSize(),//padding(paddingValues = paddingValues),
            onBack = { backStack.removeLastOrNull() },
            backStack = backStack,
            entryProvider = entryProvider {
                entry<AppRoutes.Home> {
                    FeatureLandingScreen()
                }
                entry<AppRoutes.Settings> {
                    Column {
                        Text(
                            text = "Settings"
                        )
                    }
                }
            }
        )
    }
}

@Preview
@Composable
fun LandingScreenPreview() {
    LandingScreen()
}
