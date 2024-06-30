package com.example.common.features.secondFeature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.common.features.secondFeature.ui.SecondHomeScreen
import com.example.common.features.secondFeature.ui.SecondSettingsScreen
import com.example.common.navigation.NavigationBind
import com.example.common.navigation.ScreenDestination
import com.example.common.navigation.navigationContent
import kotlinx.serialization.Serializable
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Serializable
public sealed class SecondScreenDestination() : ScreenDestination {
    @Serializable
    public data object Home : SecondScreenDestination()
    @Serializable
    public data object Settings : SecondScreenDestination()
}


@Single(binds = [NavigationBind::class])
@Named("SecondRootNavigation")
public class SecondRootNavigationBind() : NavigationBind {
    @Composable
    override operator fun invoke(modifier: Modifier) {
        navigationContent<SecondScreenDestination>(initialPage = SecondScreenDestination.Home) {
            when (it) {
                SecondScreenDestination.Home -> {
                    SecondHomeScreen {
                        goTo(SecondScreenDestination.Settings)
                    }
                }

                SecondScreenDestination.Settings -> {
                    SecondSettingsScreen {
                        back()
                    }
                }
            }
        }
    }
}

