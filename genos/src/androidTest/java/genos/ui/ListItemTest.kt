// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class ListItemTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun switchListItemTogglesFromTheWholeRow() {
        composeRule.setContent {
            var checked by remember { mutableStateOf(false) }
            ListGroup(title = "Settings") {
                item {
                    SwitchListItem(title = "Sound", checked = checked, onCheckedChange = { checked = it })
                }
            }
        }
        composeRule.onNodeWithText("Sound").assertIsOff().performClick()
        composeRule.onNodeWithText("Sound").assertIsOn()
    }

    @Test
    fun selectableListItemSelects() {
        composeRule.setContent {
            var selected by remember { mutableStateOf(false) }
            SelectableListItem(title = "Dark", selected = selected, onSelect = { selected = true })
        }
        composeRule.onNodeWithText("Dark").performClick()
        composeRule.onNodeWithText("Dark").assertIsSelected()
    }
}
