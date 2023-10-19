package com.example.common.features.simpleFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.Children
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.features.simpleFeature.ui.HomeComponent
import com.example.common.features.simpleFeature.ui.SettingsComponent
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.NavigatorWrapper
import com.example.common.navigation.ScreenDestination
import org.koin.core.annotation.Single

@Parcelize
public sealed class SimpleScreenDestination : ScreenDestination, Parcelable {
    public object Home : SimpleScreenDestination()
    public object Settings : SimpleScreenDestination()
}


@Single(binds = [NavigationBind::class])
public class SimpleRootNavigationBind(private val componentContext: ComponentContext) : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        val nav = SimpleNavigatorController(componentContext)
        Children(stack=nav.stack, modifier=modifier){
            when(it.instance) {
                SimpleScreenDestination.Home -> {
                    HomeComponent {
                        nav.navigateTo(SimpleScreenDestination.Settings)
                    }
                }
                SimpleScreenDestination.Settings -> {
                    SettingsComponent {
                        nav.goBack()
                    }
                }
            }
        }
    }
}

public class SimpleNavigatorController(componentContext: ComponentContext) : ComponentContext by componentContext,
    NavigatorWrapper<SimpleScreenDestination> {
    private val navigation = StackNavigation<SimpleScreenDestination>()
    private val _stack = childStack<SimpleScreenDestination, SimpleScreenDestination>(
        source = navigation,
        initialConfiguration = SimpleScreenDestination.Home,
        handleBackButton = true,
        childFactory = ::child
    )

    public val stack: Value<ChildStack<SimpleScreenDestination, SimpleScreenDestination>> = _stack
    private fun child(
        config: SimpleScreenDestination,
        componentContext: ComponentContext
    ): SimpleScreenDestination = config

    override fun navigateTo(destination: SimpleScreenDestination) {
        navigation.push(destination)
    }

    override fun goBack() {
        navigation.pop()
    }

    override fun goTo(destination: SimpleScreenDestination) {
        navigation.bringToFront(destination)
    }
}