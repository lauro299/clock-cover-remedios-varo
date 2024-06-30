package com.example.common.navigation.decompose.di

import androidx.compose.runtime.Composable
import io.github.xxfast.decompose.router.RouterContext
import org.koin.core.module.Module
import org.koin.dsl.module

public actual class DecomposeConfig {

    @Composable
    public operator fun invoke(rootRoute: RouterContext): Module = module {
        single<RouterContext> { rootRoute }
    }

}

/*@Single(binds = [RouterContext::class])
@Composable
public fun routerContext(state: WindowState): RouterContext = defaultRouterContext(windowState = state)*/

//@Singleton(binds = [Lifecycle::class, LifecycleRegistry::class])
//internal fun createLyfecycle() = LifecycleRegistry()
