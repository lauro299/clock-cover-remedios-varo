package com.example.common.navigation.decompose.di

import androidx.appcompat.app.AppCompatActivity
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.defaultComponentContext
import org.koin.core.module.Module
import org.koin.dsl.module

public actual class DecomposeConfig{
    public operator fun invoke(activity: AppCompatActivity): Module = module{
        single<ComponentContext> { activity.defaultComponentContext() }
    }
}