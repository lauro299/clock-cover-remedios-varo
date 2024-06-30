package com.example.common.features.secondFeature.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.xxfast.decompose.router.rememberOnRoute
import org.koin.compose.getKoin
import org.koin.compose.koinInject
import org.koin.core.Koin
import org.koin.core.parameter.parametersOf

@Composable
public fun SecondSettingsScreen(modifier: Modifier = Modifier, goBack: () -> Unit) {
    val koin = getKoin()
    val instance: SecondSettingsModel = rememberOnRoute(SecondSettingsModel::class) { context ->
        koin.get<SecondSettingsModel>() { parametersOf(context) }
    }
    Column(modifier) {
        Text("Settings component 2")
        Button(onClick = { goBack() }) {
            Text("Go back")
        }
        Text("Settings value:${instance.state}")
    }
}