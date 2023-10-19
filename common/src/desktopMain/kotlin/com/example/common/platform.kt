package com.example.common

import androidx.compose.runtime.Composable
import com.example.common.di.configDiModule
import org.koin.core.context.startKoin

public actual fun getPlatformName(): String {
    return "template-kmp"
}

@Composable
public fun UIShow() {
    startKoin {
        modules(configDiModule())
    }
    App()
}
