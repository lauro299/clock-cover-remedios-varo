package common.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import com.example.common.ui.LandingScreen
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlin.test.Test


class LandingScreenKtTest{

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun landingPageInitial()= runComposeUiTest{
        val dispatcher = StandardTestDispatcher()
        val scope = TestScope(dispatcher)
        setContent {
            LandingScreen()
        }
        waitForIdle()
        onNodeWithText("Feature 1").assertExists()
        onNodeWithText("Feature 2").assertExists()
    }

}