package com.example.common.features.simpleFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.example.common.features.simpleFeature.ui.HomeScreen
import com.example.common.features.simpleFeature.ui.SettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import io.github.xxfast.decompose.router.stack.RoutedContent
import io.github.xxfast.decompose.router.stack.Router
import io.github.xxfast.decompose.router.stack.rememberRouter
import kotlinx.serialization.Serializable
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Serializable
public sealed class SimpleScreenDestination : ScreenDestination {
    public data object Home : SimpleScreenDestination()
    public data object Settings : SimpleScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SimpleRootNavigation")
public class SimpleRootNavigationBind() : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        val router: Router<SimpleScreenDestination> = rememberRouter(SimpleScreenDestination::class){
            listOf(SimpleScreenDestination.Home)
        }
        RoutedContent(router) {
            when (it) {
                SimpleScreenDestination.Home -> {
                    HomeScreen {
                        router.push(SimpleScreenDestination.Settings)
                    }
                }

                SimpleScreenDestination.Settings -> {
                    SettingsScreen {
                        router.pop()
                    }
                }
            }
        }
    }
}

