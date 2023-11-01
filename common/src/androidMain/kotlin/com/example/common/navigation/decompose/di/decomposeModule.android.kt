package com.example.common.navigation.decompose.di

import androidx.appcompat.app.AppCompatActivity
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.defaultComponentContext
import io.github.xxfast.decompose.router.RouterContext
import io.github.xxfast.decompose.router.defaultRouterContext
import org.koin.core.module.Module
import org.koin.dsl.module

public actual class DecomposeConfig{
    public operator fun invoke(activity: AppCompatActivity): Module = module{
        single<RouterContext> { activity.defaultRouterContext() }
    }
}