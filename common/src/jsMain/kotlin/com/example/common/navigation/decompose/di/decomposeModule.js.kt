package com.example.common.navigation.decompose.di

import io.github.xxfast.decompose.router.RouterContext
import org.koin.core.module.Module
import org.koin.dsl.module

public actual class DecomposeConfig{
    public operator fun invoke(rootRouter: RouterContext):Module = module {
        single<RouterContext> { rootRouter }
    }
}


//@Single(binds = [RouterContext::class])
//public fun routerContext(lifecycle: Lifecycle): RouterContext = RouterContext(lifecycle)

//@Singleton(binds = [Lifecycle::class, LifecycleRegistry::class])
//internal fun createLyfecycle() = LifecycleRegistry()
