package com.complycube.testandroidapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.complycube.testandroidapp.ui.theme.TestAndroidAppTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ItemListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testItems = List(5) { index ->
        Item(
            id = index + 1,
            title = "Item ${index + 1}",
            subtitle = "Description for item ${index + 1}"
        )
    }

    @Test
    fun itemList_isDisplayed() {
        composeTestRule.setContent {
            TestAndroidAppTheme {
                ItemList(items = testItems)
            }
        }

        composeTestRule.onNodeWithTag("item_list").assertIsDisplayed()
    }

    @Test
    fun itemList_showsTitles() {
        composeTestRule.setContent {
            TestAndroidAppTheme {
                ItemList(items = testItems)
            }
        }

        composeTestRule.onNodeWithText("Item 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Item 3").assertIsDisplayed()
        composeTestRule.onNodeWithText("Item 5").assertIsDisplayed()
    }

    @Test
    fun itemList_showsSubtitles() {
        composeTestRule.setContent {
            TestAndroidAppTheme {
                ItemList(items = testItems)
            }
        }

        composeTestRule.onNodeWithText("Description for item 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Description for item 5").assertIsDisplayed()
    }

    @Test
    fun itemList_withEmptyList_showsNoItems() {
        composeTestRule.setContent {
            TestAndroidAppTheme {
                ItemList(items = emptyList())
            }
        }

        composeTestRule.onNodeWithText("Item 1").assertDoesNotExist()
    }
}
