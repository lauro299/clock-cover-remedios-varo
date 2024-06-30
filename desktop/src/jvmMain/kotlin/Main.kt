import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.example.common.UIShow
import com.example.common.di.configDiModule
import com.example.common.navigation.decompose.di.DecomposeConfig
import io.github.xxfast.decompose.router.defaultRouterContext
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin

fun main() {
    startKoin {
        modules(configDiModule())
    }
    application {
        val windowState: WindowState = rememberWindowState()
        val decomposeModule = DecomposeConfig()(rootRoute = defaultRouterContext(windowState = windowState))
        remember { loadKoinModules(decomposeModule) }
        Window(title = "App Template kmp", state = windowState, onCloseRequest = ::exitApplication) {
            MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                UIShow()
            }
        }
    }
}
