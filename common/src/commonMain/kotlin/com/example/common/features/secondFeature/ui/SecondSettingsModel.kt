package com.example.common.features.secondFeature.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.arkivanov.decompose.ComponentContext
import com.example.common.features.secondFeature.domain.useCase.GetSettings
import io.github.xxfast.decompose.router.RouterContext
import io.github.xxfast.decompose.router.state
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.Single
import kotlin.coroutines.CoroutineContext

@Single
public class SecondSettingsModel(@InjectedParam context: RouterContext, detail: GetSettings) :
    ComponentContext by context, CoroutineScope {

    override val coroutineContext: CoroutineContext = Dispatchers.Main

    private val initialState: String = context.state(detail()){ state }
    public var state: String by mutableStateOf(initialState)
        private set

}