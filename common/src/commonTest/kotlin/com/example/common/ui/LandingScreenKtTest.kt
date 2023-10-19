package com.example.common.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import kotlin.test.Test


class LandingScreenKtTest{

    @get:Rule
    val compose = createComposeRule()
    @Test
    fun `landing page initial`(){
        val dispatcher = StandardTestDispatcher()
        val scope = TestScope(dispatcher)
        scope.runTest{
            compose.setContent {
                LandingScreen()
            }
            compose.awaitIdle()
            compose.onNodeWithText("Feature 1").assertExists()
            compose.onNodeWithText("Feature 2").assertExists()
        }
    }

}