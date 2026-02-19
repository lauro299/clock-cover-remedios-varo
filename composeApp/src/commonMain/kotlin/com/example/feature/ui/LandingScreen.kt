package com.example.feature.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.feature.navigation.Navigation
import com.example.feature.navigation.config
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun LandingScreen() {
    Scaffold { paddingValues ->
        val backStack = rememberNavBackStack(configuration = config, Navigation.Home)
        val windowAdaptiveInfo = currentWindowAdaptiveInfo()
        val directive = remember(windowAdaptiveInfo) {
            calculatePaneScaffoldDirective(windowAdaptiveInfo)
                .copy(horizontalPartitionSpacerSize = 0.dp)
        }
        val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>(directive = directive)
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(paddingValues = paddingValues),
            onBack = { backStack.removeLastOrNull() },
            sceneStrategy = listDetailStrategy,
            entryProvider = entryProvider {
                entry<Navigation.Home>(
                    metadata = ListDetailSceneStrategy.listPane(
                        detailPlaceholder = {
                            Column(
                                modifier = Modifier.background(Color.Yellow)
                            ) {
                                Text("Choose a conversation from the list")
                            }
                        }
                    )
                ) {
                    val viewModel = koinInject<HomeScreenViewModel>()
                    HomeScreen(
                        modifier = Modifier.fillMaxSize(), viewModel = viewModel,
                        toDetail = {
                            backStack.add(Navigation.Detail)
                        })
                }
                entry<Navigation.Detail>(
                    metadata = ListDetailSceneStrategy.detailPane()
                ) {
                    DetailScreen(
                        modifier = Modifier.fillMaxSize(),
                        back = {
                            backStack.removeLastOrNull()
                        })
                }
            }
        )
    }
}