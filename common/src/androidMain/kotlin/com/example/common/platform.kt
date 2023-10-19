package com.example.common

import androidx.compose.runtime.Composable

public actual fun getPlatformName(): String {
    return "template-kmp"
}

@Composable
public fun UIShow() {
    App()
}
