package com.example.common.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

public interface NavigationBind{
    @Composable
    public operator fun invoke(modifier: Modifier)
}