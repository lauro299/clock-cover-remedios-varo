package com.example.feature.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.koin.core.annotation.KoinViewModel
import org.koin.core.annotation.Named

@KoinViewModel
class HomeScreenViewModel(
   @Named("di") private val text: String
): ViewModel() {
    val state: StateFlow<HomeScreenState>
    field = MutableStateFlow(HomeScreenState(
        text = text
    ))


}


data class HomeScreenState(
    val text: String
)
