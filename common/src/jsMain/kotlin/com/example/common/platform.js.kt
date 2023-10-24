package com.example.common

import androidx.compose.runtime.Composable
import com.example.common.di.configDiModule
import io.github.xxfast.decompose.router.RouterContext
import org.koin.core.context.startKoin

public actual fun getPlatformName(): String {
    return "platform JS"
}

@Composable
public fun UIShow(router: RouterContext) {
    startKoin {
        modules(configDiModule())
    }
    App(router)
}
