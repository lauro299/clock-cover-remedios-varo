package com.example.common.navigation.decompose.di

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.Lifecycle
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import org.koin.core.annotation.Singleton

@Singleton(binds = [ComponentContext::class])
public actual class DecomposeConfig(lifecycle: Lifecycle): ComponentContext by DefaultComponentContext(lifecycle)

@Singleton(binds = [Lifecycle::class])
internal fun createLyfecycle() = LifecycleRegistry()
