package com.example.feature.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Serializable
internal sealed class Navigation: NavKey{
    @Serializable
    data object Home : Navigation(), NavKey//, NavKey
    @Serializable
    data object Detail: Navigation()//, NavKey
}

internal val config = SavedStateConfiguration{
    serializersModule = SerializersModule{
        polymorphic(NavKey::class){
            subclass(Navigation.Home::class, Navigation.Home.serializer())
            subclass(Navigation.Detail::class, Navigation.Detail.serializer())
        }
    }
}