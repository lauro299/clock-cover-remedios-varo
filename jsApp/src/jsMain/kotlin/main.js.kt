import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow
import com.example.common.UIShow
import com.example.common.di.configDiModule
import com.example.common.navigation.decompose.di.DecomposeConfig
import io.github.xxfast.decompose.router.defaultRouterContext
import org.jetbrains.skiko.wasm.onWasmReady
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val router = defaultRouterContext()
    startKoin {
        modules(configDiModule())
    }
    loadKoinModules(DecomposeConfig()(rootRouter = router))
    onWasmReady {
        CanvasBasedWindow(canvasElementId = "ComposeTarget") {
            UIShow()
        }
    }
}
