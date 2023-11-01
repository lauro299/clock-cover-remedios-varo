package com.example.common.features.secondFeature.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.example.common.features.secondFeature.domain.useCase.GetSettings
import io.github.xxfast.decompose.router.SavedStateHandle
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.Single

@Single()
public class SecondSettingsModel(@InjectedParam savedState: SavedStateHandle, detail: GetSettings) : InstanceKeeper.Instance {
    private val initialState: String = savedState.get() ?: detail()
    public var state: String by mutableStateOf(initialState)
        private set

    override fun onDestroy() {
    }

}