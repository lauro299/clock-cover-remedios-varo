package com.example.common.navigation.decompose.di

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.lifecycle.Lifecycle
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import io.github.xxfast.decompose.router.RouterContext
import org.koin.core.annotation.Single
import org.koin.core.annotation.Singleton

//@Singleton(binds = [ComponentContext::class])
//public actual class DecomposeConfig(lifecycle: Lifecycle): ComponentContext by DefaultComponentContext(lifecycle)

public actual class DecomposeConfig()

@Single(binds = [RouterContext::class])
public fun routerContext(lifecycle: Lifecycle): RouterContext = RouterContext(lifecycle)

@Singleton(binds = [Lifecycle::class, LifecycleRegistry::class])
internal fun createLyfecycle() = LifecycleRegistry()
