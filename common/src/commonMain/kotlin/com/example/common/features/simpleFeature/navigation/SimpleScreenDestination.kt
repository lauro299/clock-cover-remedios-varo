package com.example.common.features.simpleFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.Children
import com.arkivanov.decompose.extensions.compose.jetbrains.subscribeAsState
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.features.simpleFeature.ui.HomeScreen
import com.example.common.features.simpleFeature.ui.SettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Parcelize
public sealed class SimpleScreenDestination : ScreenDestination, Parcelable {
    public object Home : SimpleScreenDestination()
    public object Settings : SimpleScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SimpleRootNavigation")
public class SimpleRootNavigationBind(
    private val componentContext: ComponentContext,
    private val nav: SimpleNavigatorController = SimpleNavigatorController(
        componentContext
    )
) : NavigationBind {

    @Composable
    override operator fun invoke(modifier: Modifier) {
        val stack by nav.stack.subscribeAsState()
        Children(stack = stack, modifier = modifier) {
            when (it.instance) {
                SimpleScreenDestination.Home -> {
                    HomeScreen {
                        nav.navigateTo(SimpleScreenDestination.Settings)
                    }
                }

                SimpleScreenDestination.Settings -> {
                    SettingsScreen {
                        nav.goBack()
                    }
                }
            }
        }
    }
}

