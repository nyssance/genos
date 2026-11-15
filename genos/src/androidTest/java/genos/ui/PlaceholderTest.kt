// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class PlaceholderTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showsTitleAndMessage() {
        composeRule.setContent { Placeholder(title = "No selection", message = "Pick a user") }
        composeRule.onNodeWithText("No selection").assertIsDisplayed()
        composeRule.onNodeWithText("Pick a user").assertIsDisplayed()
    }

    @Test
    fun omitsTheMessageWhenAbsent() {
        composeRule.setContent { Placeholder(title = "No selection") }
        composeRule.onNodeWithText("No selection").assertIsDisplayed()
        composeRule.onNodeWithText("Pick a user").assertDoesNotExist()
    }
}
