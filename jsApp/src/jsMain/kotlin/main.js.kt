import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.window.Window
import com.arkivanov.essenty.backhandler.BackDispatcher
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.arkivanov.essenty.lifecycle.resume
import com.arkivanov.essenty.lifecycle.stop
import com.example.common.UIShow
import com.example.jsApp.utils.BrowserViewportWindow
import io.github.xxfast.decompose.router.LocalRouterContext
import io.github.xxfast.decompose.router.RouterContext
import kotlinx.browser.document
import org.jetbrains.skiko.wasm.onWasmReady
import org.w3c.dom.Document

fun main() {
    onWasmReady {
        val router = defaultRouterContext()
        Window("demo1") {
            CompositionLocalProvider(LocalRouterContext provides router) {
                MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                    BrowserViewportWindow {
                        UIShow(router)
                    }
                }
            }
        }
    }
}

fun defaultRouterContext(): RouterContext {
    val backDispatcher = BackDispatcher()
    val lifecycle = LifecycleRegistry()
    lifecycle.attachToDocument()
    return RouterContext(lifecycle = lifecycle, backHandler = backDispatcher)
}

// Attaches the LifecycleRegistry to the document
private fun LifecycleRegistry.attachToDocument() {
    fun onVisibilityChanged() = if (document.visibilityState == "visible") resume() else stop()
    onVisibilityChanged()
    document.addEventListener(type = "visibilitychange", callback = { onVisibilityChanged() })
}

private val Document.visibilityState: String
    get() = asDynamic().visibilityState.unsafeCast<String>()
