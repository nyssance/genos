// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.nyssance.genos.R
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

class ScreensTest : ComposeTest() {
    @Test
    fun listScreenShowsTheEmptyState() {
        composeRule.setContent {
            ListScreen<String>(title = "Users", load = { emptyList() }, key = { it }, onOpenItem = {}) { Text(it) }
        }
        waitForOne(hasText(string(R.string.genos_empty)))
    }

    @Test
    fun listScreenRendersPagesAndOpensItems() {
        var opened: String? = null
        composeRule.setContent {
            ListScreen(
                title = "Users",
                load = { page -> if (page == 1) listOf("alice", "bob") else emptyList() },
                key = { it },
                onOpenItem = { opened = it },
            ) { Text(it) }
        }
        waitForOne(hasText("bob"))
        composeRule.onNodeWithText("alice").performClick()
        assertEquals("alice", opened)
    }

    @Test
    fun listScreenRetriesAfterAnError() {
        var fail = true
        composeRule.setContent {
            ListScreen(
                title = "Users",
                load = { page ->
                    if (fail) throw IOException("offline")
                    if (page == 1) listOf("alice") else emptyList()
                },
                key = { it },
                onOpenItem = {},
            ) { Text(it) }
        }
        waitForOne(hasText("offline"))
        fail = false
        composeRule.onNodeWithContentDescription(string(R.string.genos_retry)).performClick()
        waitForOne(hasText("alice"))
    }

    @Test
    fun listScreenRefreshReloads() {
        var loads = 0
        composeRule.setContent {
            ListScreen(
                title = "Users",
                load = { page ->
                    if (page == 1) {
                        loads++
                        listOf("load $loads")
                    } else {
                        emptyList()
                    }
                },
                key = { it },
                onOpenItem = {},
                navigateBack = {},
            ) { Text(it) }
        }
        waitForOne(hasText("load 1"))
        composeRule.onNodeWithContentDescription(string(R.string.genos_refresh)).performClick()
        waitForOne(hasText("load 2"))
        waitForOne(hasContentDescription(string(R.string.genos_back)))
    }

    @Test
    fun detailScreenRendersLoadedData() {
        var backs = 0
        composeRule.setContent {
            DetailScreen(title = "User", load = { "alice" }, navigateBack = { backs++ }) { data, _ ->
                Text("Hello $data")
            }
        }
        waitForOne(hasText("Hello alice"))
        composeRule.onNodeWithContentDescription(string(R.string.genos_back)).performClick()
        assertEquals(1, backs)
    }

    @Test
    fun detailScreenRetriesAfterAnError() {
        var fail = true
        composeRule.setContent {
            DetailScreen(
                title = "User",
                load = { if (fail) throw IOException("offline") else "alice" },
            ) { data, _ -> Text("Hello $data") }
        }
        waitForOne(hasText("offline"))
        fail = false
        composeRule.onNodeWithContentDescription(string(R.string.genos_retry)).performClick()
        waitForOne(hasText("Hello alice"))
    }

    @Test
    fun detailScreenRefreshKeepsContentAndReloads() {
        var loads = 0
        composeRule.setContent {
            DetailScreen(title = "User", load = { ++loads }) { data, _ -> Text("load $data") }
        }
        waitForOne(hasText("load 1"))
        composeRule.onNodeWithContentDescription(string(R.string.genos_refresh)).performClick()
        waitForOne(hasText("load 2"))
    }

    @Test
    fun screenShowsTitleActionsBackAndContent() {
        var backs = 0
        var actions = 0
        composeRule.setContent {
            Screen(
                title = "Settings",
                navigateBack = { backs++ },
                actions = { TextButton(onClick = { actions++ }) { Text("Save") } },
            ) { Text("Body") }
        }
        composeRule.onNodeWithText("Settings").assertExists()
        composeRule.onNodeWithText("Body").assertExists()
        composeRule.onNodeWithText("Save").performClick()
        composeRule.onNodeWithContentDescription(string(R.string.genos_back)).performClick()
        assertEquals(1, actions)
        assertEquals(1, backs)
    }

    @Test
    fun screenWithoutNavigateBackHasNoBackButton() {
        composeRule.setContent { Screen(title = "Home") { Text("Body") } }
        composeRule.onNodeWithContentDescription(string(R.string.genos_back)).assertDoesNotExist()
    }

    @Test
    fun webScreenShowsItsTitle() {
        composeRule.setContent { WebScreen(title = "Help", url = "https://example.com", navigateBack = {}) }
        composeRule.onNodeWithText("Help").assertExists()
        composeRule.onNodeWithContentDescription(string(R.string.genos_back)).assertExists()
    }
}
