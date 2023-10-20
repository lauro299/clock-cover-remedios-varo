package com.example.common.features.secondFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.Children
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.features.secondFeature.ui.SecondHomeScreen
import com.example.common.features.secondFeature.ui.SecondSettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Parcelize
public sealed class SecondScreenDestination : ScreenDestination, Parcelable {

    public object Home : SecondScreenDestination()
    public object Settings : SecondScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SecondRootNavigation")
public class SecondRootNavigationBind(
    @InjectedParam private val componentContext: ComponentContext,
    private val nav: SecondNavigatorController = SecondNavigatorController(componentContext)
) : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        val nav = SecondNavigatorController(componentContext)
        Children(stack = nav.stack, modifier = modifier) {
            when (it.instance) {
                SecondScreenDestination.Home -> {
                    SecondHomeScreen {
                        nav.navigateTo(SecondScreenDestination.Settings)
                    }
                }

                SecondScreenDestination.Settings -> {
                    SecondSettingsScreen {
                        nav.goBack()
                    }
                }
            }
        }
    }
}

