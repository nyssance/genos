// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.nyssance.genos.R
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

class ComponentsTest : ComposeTest() {
    @Test
    fun listItemShowsAllSlotsAndClicks() {
        var clicks = 0
        composeRule.setContent {
            ListItem(
                title = "Title",
                subtitle = "Subtitle",
                value = "Value",
                leadingContent = { Text("Leading") },
                onClick = { clicks++ },
            )
        }
        listOf("Subtitle", "Value", "Leading").forEach { composeRule.onNodeWithText(it).assertExists() }
        composeRule.onNodeWithText("Title").performClick()
        assertEquals(1, clicks)
    }

    @Test
    fun selectableListItemSelects() {
        composeRule.setContent {
            var selected by remember { mutableStateOf(false) }
            SelectableListItem(title = "Dark", selected = selected, onSelect = { selected = true }, value = "On")
        }
        composeRule.onNodeWithText("Dark").performClick()
        composeRule.onNodeWithText("Dark").assertIsSelected()
    }

    @Test
    fun switchListItemTogglesFromTheWholeRow() {
        composeRule.setContent {
            var checked by remember { mutableStateOf(false) }
            SwitchListItem(title = "Sound", subtitle = "Ring", checked = checked, onCheckedChange = { checked = it })
        }
        composeRule.onNodeWithText("Sound").assertIsOff().performClick()
        composeRule.onNodeWithText("Sound").assertIsOn()
    }

    @Test
    fun cardListItemIsClickableOnlyWithOnClick() {
        var clicks = 0
        composeRule.setContent {
            CardListItem(title = "Static", subtitle = "Card", value = "1")
            CardListItem(title = "Tappable", onClick = { clicks++ })
        }
        composeRule.onNodeWithText("Static").assertExists()
        composeRule.onNodeWithText("Tappable").performClick()
        assertEquals(1, clicks)
    }

    @Test
    fun listGroupRendersTitleAndEveryItem() {
        composeRule.setContent {
            ListGroup(title = "Rows") {
                item { ListItem(title = "First") }
                item { ListItem(title = "Second") }
                item { ListItem(title = "Third") }
            }
        }
        listOf("Rows", "First", "Second", "Third").forEach { composeRule.onNodeWithText(it).assertExists() }
    }

    @Test
    fun sectionedListRendersHeadersAndItems() {
        composeRule.setContent {
            SectionedList(
                sections = listOf(ListSection("A", listOf("Alice")), ListSection("B", listOf("Bob"))),
                key = { it },
            ) { Text(it) }
        }
        listOf("A", "Alice", "B", "Bob").forEach { composeRule.onNodeWithText(it).assertExists() }
    }

    @Test
    fun placeholderShowsTitleAndOptionalMessage() {
        composeRule.setContent { Placeholder(title = "No selection", message = "Pick a user") }
        composeRule.onNodeWithText("No selection").assertExists()
        composeRule.onNodeWithText("Pick a user").assertExists()
    }

    @Test
    fun placeholderOmitsAMissingMessage() {
        composeRule.setContent { Placeholder(title = "No selection") }
        composeRule.onNodeWithText("No selection").assertExists()
        composeRule.onNodeWithText("Pick a user").assertDoesNotExist()
    }

    @Test
    fun loadErrorShowsTheCauseAndRetries() {
        var retries = 0
        composeRule.setContent { LoadError(IOException("offline")) { retries++ } }
        composeRule.onNodeWithText("offline").assertExists()
        composeRule.onNodeWithContentDescription(string(R.string.genos_retry)).performClick()
        assertEquals(1, retries)
    }

    @Test
    fun appendErrorShowsTheCauseAndRetries() {
        var retries = 0
        composeRule.setContent { AppendError(IOException("page failed")) { retries++ } }
        composeRule.onNodeWithText("page failed").assertExists()
        composeRule.onNodeWithContentDescription(string(R.string.genos_retry)).performClick()
        assertEquals(1, retries)
    }

    @Test
    fun loadingStatesAndCenteredRender() {
        composeRule.setContent {
            Loading()
            AppendLoading()
            Centered { Text("Centered") }
        }
        composeRule.onNodeWithText("Centered").assertExists()
    }

    @Test
    fun markdownTextRendersTheText() {
        composeRule.setContent { MarkdownText("# Heading\n\nBody text") }
        waitForOne(hasText("Heading"))
    }

    @Test
    fun videoPlayerComposesAndDisposes() {
        var shown by mutableStateOf(true)
        composeRule.setContent {
            if (shown) {
                VideoPlayer(url = "https://example.com/video.mp4", playing = false, repeat = false)
            }
        }
        composeRule.waitForIdle()
        shown = false
        composeRule.waitForIdle()
    }
}
