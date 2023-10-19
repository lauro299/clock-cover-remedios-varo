package com.example.common.features.simpleFeature.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.common.getPlatformName
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
public fun HomeComponent(modifier: Modifier = Modifier, goTo: () -> Unit) {
    val di = koinInject<String>(qualifier = named("di"))
    Column(modifier) {
        Text(text = getPlatformName())
        Text("DI value:$di")
        Button(onClick = {
            goTo()
        }) {
            Text("Go to Settings")
        }
    }
}