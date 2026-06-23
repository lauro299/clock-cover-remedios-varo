package com.example.application

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import com.example.feature.navigation.Navigation
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Serializable
sealed class AppRoutes: NavKey{
    @Serializable
    object Home: AppRoutes()
    @Serializable
    object Settings: AppRoutes()
}

internal val config = SavedStateConfiguration{
    serializersModule = SerializersModule{
        polymorphic(NavKey::class){
            subclass(AppRoutes.Home::class, AppRoutes.Home.serializer())
            subclass(AppRoutes.Settings::class, AppRoutes.Settings.serializer())
        }
    }
}
