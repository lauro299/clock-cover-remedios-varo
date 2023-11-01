package com.example.common.navigation.decompose.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.router.stack.replaceCurrent
import com.arkivanov.essenty.parcelable.Parcelable
import com.example.common.navigation.NavigatorController
import com.example.common.navigation.ScreenDestination
import io.github.xxfast.decompose.router.Router
import io.github.xxfast.decompose.router.rememberRouter
import kotlin.reflect.KClass

public fun <C> Router<C>.toLocalNavigator(): NavigatorController<C> where C : Parcelable, C : ScreenDestination {
    return object : NavigatorController<C> {
        override fun navigateTo(destination: C) {
            push(destination)
        }

        override fun goBack() {
            pop()
        }

        override fun goTo(destination: C) {
            replaceCurrent(destination)
        }

    }
}

@Composable
public fun <C> rememberRouterNavigator(
    type: KClass<C>,
    handleBackButton: Boolean = true,
    initialStack: () -> List<C>,
): Pair<Router<C>, NavigatorController<C>> where C : Parcelable, C : ScreenDestination {
    val router: Router<C> = rememberRouter(
        type = type,
        initialStack = initialStack,
        handleBackButton = handleBackButton
    )
    val navigator by remember { derivedStateOf { router.toLocalNavigator() } }
    return Pair(router, navigator)
}

@Composable
public fun <C> rememberRouterNavigator(
    type: KClass<C>,
    key: Any,
    handleBackButton: Boolean = true,
    initialStack: () -> List<C>,
): Pair<Router<C>, NavigatorController<C>> where C : Parcelable, C : ScreenDestination {
    val router: Router<C> = rememberRouter(
        type = type,
        key = key,
        initialStack = initialStack,
        handleBackButton = handleBackButton
    )
    val navigator by remember { derivedStateOf { router.toLocalNavigator() } }
    return Pair(router, navigator)
}