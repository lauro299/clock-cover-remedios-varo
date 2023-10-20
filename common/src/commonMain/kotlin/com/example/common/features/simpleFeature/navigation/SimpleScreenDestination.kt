package com.example.common.features.simpleFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.Children
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.features.simpleFeature.ui.HomeScreen
import com.example.common.features.simpleFeature.ui.SettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import io.github.xxfast.decompose.router.Router
import io.github.xxfast.decompose.router.content.RoutedContent
import io.github.xxfast.decompose.router.rememberRouter
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Parcelize
public sealed class SimpleScreenDestination : ScreenDestination, Parcelable {
    public object Home : SimpleScreenDestination()
    public object Settings : SimpleScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SimpleRootNavigation")
public class SimpleRootNavigationBind() : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        val router: Router<SimpleScreenDestination> = rememberRouter(
            type = SimpleScreenDestination::class,
            handleBackButton = true
        ) {
            listOf(SimpleScreenDestination.Home)
        }
        RoutedContent(router = router) {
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

