import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.arkivanov.decompose.ExperimentalDecomposeApi
import com.arkivanov.decompose.extensions.compose.jetbrains.lifecycle.LifecycleController
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.example.common.UIShow
import com.example.common.di.configDiModule
import org.koin.compose.koinInject
import org.koin.core.context.startKoin

@OptIn(ExperimentalDecomposeApi::class)
fun main() {
    startKoin {
        modules(configDiModule())
    }
    application {
        val windowState: WindowState = rememberWindowState()
        LifecycleController(lifecycleRegistry = koinInject<LifecycleRegistry>(), windowState)
        Window(state = windowState, onCloseRequest = ::exitApplication) {
            MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                UIShow()
            }
        }
    }
}
