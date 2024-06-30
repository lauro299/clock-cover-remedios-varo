package com.example.common.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import io.github.xxfast.decompose.router.stack.RoutedContent
import io.github.xxfast.decompose.router.stack.Router
import io.github.xxfast.decompose.router.stack.rememberRouter
import kotlinx.serialization.Serializable

public interface NavigationBind {
    @Composable
    public operator fun invoke(modifier: Modifier)
}

public interface NavigationController<C : @Serializable Any> {
    public fun goTo(screen: C): Unit
    public fun back(): Unit
}

public class NavigationContext<C : @Serializable Any>(private val router: Router<C>) : StackNavigation<C> by router,
    NavigationController<C> {

    override fun goTo(screen: C) {
        push(screen)
    }

    override fun back() {
        pop()
    }
}

@Composable
public inline fun <reified C : @Serializable Any> NavigationBind.navigationContent(
    initialPage: C,
    noinline body: @Composable NavigationContext<C>.(C) -> Unit
) {
    val router: Router<C> = rememberRouter(C::class) {
        listOf(initialPage)
    }
    val navigationContext = NavigationContext(router)
    RoutedContent(router) {
        body(navigationContext, it)
    }
}