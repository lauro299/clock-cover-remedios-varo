package com.example.common.features.secondFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.example.common.features.secondFeature.ui.SecondHomeScreen
import com.example.common.features.secondFeature.ui.SecondSettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import io.github.xxfast.decompose.router.stack.RoutedContent
import io.github.xxfast.decompose.router.stack.Router
import io.github.xxfast.decompose.router.stack.rememberRouter
import kotlinx.serialization.Serializable
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Serializable
public sealed class SecondScreenDestination() : ScreenDestination{

    public data object Home : SecondScreenDestination()
    public data object Settings : SecondScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SecondRootNavigation")
public class SecondRootNavigationBind() : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        val router: Router<SecondScreenDestination> = rememberRouter(SecondScreenDestination::class){
           listOf(SecondScreenDestination.Home)
        }
        RoutedContent(router= router){
            when (it) {
                SecondScreenDestination.Home -> {
                    SecondHomeScreen {
                        router.push(SecondScreenDestination.Settings)
                    }
                }
                SecondScreenDestination.Settings -> {
                    SecondSettingsScreen {
                        router.pop()
                    }
                }
            }
        }
    }
}

