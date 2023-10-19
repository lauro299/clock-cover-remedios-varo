package com.example.common.features.secondFeature.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
public fun SecondHomeScreen(modifier: Modifier = Modifier, goTo: () -> Unit) {
    val di = koinInject<String>(qualifier = named("di"))
    Column(modifier) {
        Text("DI value:$di")
        Button(onClick = {
            goTo()
        }) {
            Text("Go to Settings")
        }
    }
}