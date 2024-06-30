package com.example.common.features.simpleFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.example.common.features.simpleFeature.ui.HomeScreen
import com.example.common.features.simpleFeature.ui.SettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import com.example.common.navigation.navigationContent
import io.github.xxfast.decompose.router.stack.RoutedContent
import io.github.xxfast.decompose.router.stack.Router
import io.github.xxfast.decompose.router.stack.rememberRouter
import kotlinx.serialization.Serializable
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Serializable
public sealed class SimpleScreenDestination : ScreenDestination {
    @Serializable
    public data object Home : SimpleScreenDestination()
    @Serializable
    public data object Settings : SimpleScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SimpleRootNavigation")
public class SimpleRootNavigationBind() : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        navigationContent<SimpleScreenDestination>(initialPage = SimpleScreenDestination.Home) {
            when (it) {
                SimpleScreenDestination.Home -> {
                    HomeScreen {
                        goTo(SimpleScreenDestination.Settings)
                    }
                }

                SimpleScreenDestination.Settings -> {
                    SettingsScreen {
                        back()
                    }
                }
            }
        }
    }
}

