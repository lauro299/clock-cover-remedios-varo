package com.example.common.features.secondFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.extensions.compose.jetbrains.stack.Children
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.router.stack.replaceCurrent
import com.arkivanov.essenty.parcelable.Parcelable
import com.arkivanov.essenty.parcelable.Parcelize
import com.example.common.features.secondFeature.ui.SecondHomeScreen
import com.example.common.features.secondFeature.ui.SecondSettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import com.example.common.navigation.decompose.di.rememberRouterNavigator
import com.example.common.navigation.decompose.di.toLocalNavigator
import io.github.xxfast.decompose.router.Router
import io.github.xxfast.decompose.router.content.RoutedContent
import io.github.xxfast.decompose.router.rememberRouter
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Parcelize
public sealed class SecondScreenDestination : ScreenDestination, Parcelable {

    public object Home : SecondScreenDestination()
    public object Settings : SecondScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SecondRootNavigation")
public class SecondRootNavigationBind() : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        val (router, navigator) = rememberRouterNavigator(
            type = SecondScreenDestination::class,
            handleBackButton = true
        ) {
            listOf(SecondScreenDestination.Home)
        }
        RoutedContent(router= router){
            when (it) {
                SecondScreenDestination.Home -> {
                    SecondHomeScreen {
                        navigator.navigateTo(SecondScreenDestination.Settings)
                    }
                }
                SecondScreenDestination.Settings -> {
                    SecondSettingsScreen {
                        navigator.goBack()
                    }
                }
            }
        }
    }
}

