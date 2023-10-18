package com.example.common.navigation.decompose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.Children
import com.arkivanov.decompose.extensions.compose.jetbrains.subscribeAsState
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.getPlatformName
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.NavigatorWrapper
import com.example.common.navigation.ScreenDestination
import org.koin.compose.koinInject
import org.koin.core.annotation.Single
import org.koin.core.qualifier.named

public sealed interface DecomposeScreenDestination : ScreenDestination, Parcelable

@Parcelize
public sealed class SimpleDecomposeScreenDestination : DecomposeScreenDestination {
    public object Home : SimpleDecomposeScreenDestination()
    public object Settings : SimpleDecomposeScreenDestination()
}

@Single(binds = [NavigationBind::class])
public class DecomposeNavigationBind( private val componentContext: ComponentContext): NavigationBind{
    @Composable
    override operator fun invoke(modifier: Modifier) {
        val nav = SimpleRootComponent(componentContext)
        val childStack = nav.stack.subscribeAsState()
        //val activeComponent = childStack.value.active.instance
        Children(stack = nav.stack, modifier = modifier) { childStackInstance ->
            when (childStackInstance.instance) {
                SimpleDecomposeScreenDestination.Home -> {
                    val di: String = koinInject(qualifier = named("di"))
                    Surface {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center,
                        ) {
                            Column {
                                Text(getPlatformName())
                                Text("DI: $di")
                                Button(onClick = { nav.navigateTo(SimpleDecomposeScreenDestination.Settings) }) {
                                    Text("Go to Settings")
                                }
                            }
                        }
                    }
                }
                SimpleDecomposeScreenDestination.Settings -> {
                    Column {
                        Text("Settings")
                        Button(onClick = { nav.goBack() }) {
                            Text("Go Back")
                        }
                    }
                }
            }
        }
    }
}
public class SimpleRootComponent(componentContext: ComponentContext) : ComponentContext by componentContext,NavigatorWrapper<SimpleDecomposeScreenDestination> {
    private val navigation = StackNavigation<DecomposeScreenDestination>()
    private val _stack = childStack<DecomposeScreenDestination, DecomposeScreenDestination>(
        source = navigation,
        initialConfiguration = SimpleDecomposeScreenDestination.Home,
        handleBackButton = true,
        childFactory = ::child
    )

    public val stack: Value<ChildStack<DecomposeScreenDestination, DecomposeScreenDestination>> = _stack
    private fun child(
        config: DecomposeScreenDestination,
        componentContext: ComponentContext
    ): DecomposeScreenDestination = config

    override fun navigateTo(destination: SimpleDecomposeScreenDestination) {
        navigation.push(destination)
    }
    override fun goBack() {
        navigation.pop()
    }

    override fun goTo(destination: SimpleDecomposeScreenDestination) {
        navigation.bringToFront(destination)
    }
}