package com.complycube.testandroidapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun button_isDisplayed() {
        composeTestRule.setContent {
            MainScreen()
        }
        composeTestRule.onNodeWithTag("agents_button").assertIsDisplayed()
    }

    @Test
    fun button_hasCorrectLabel() {
        composeTestRule.setContent {
            MainScreen()
        }
        composeTestRule.onNodeWithText("Click me").assertIsDisplayed()
    }

    @Test
    fun button_click_triggersCallback() {
        var clicked = false
        composeTestRule.setContent {
            MainScreen(onButtonClick = { clicked = true })
        }
        composeTestRule.onNodeWithTag("agents_button").performClick()
        assertTrue(clicked)
    }
}
