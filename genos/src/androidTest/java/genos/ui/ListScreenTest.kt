// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.material3.Text
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.nyssance.genos.R
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import java.io.IOException

class ListScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    private fun waitForOne(matcher: SemanticsMatcher) =
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodes(matcher).fetchSemanticsNodes().size == 1
        }

    @Test
    fun emptyListShowsTheEmptyState() {
        composeRule.setContent {
            ListScreen<String>(
                title = "Users",
                load = { emptyList() },
                key = { it },
                onOpenItem = {},
            ) { Text(it) }
        }
        waitForOne(hasText(context.getString(R.string.genos_empty)))
    }

    @Test
    fun loadedItemsRenderAndOpen() {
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
    fun errorShowsTheMessageAndRetryRecovers() {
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
        composeRule.onNodeWithContentDescription(context.getString(R.string.genos_retry)).performClick()
        waitForOne(hasText("alice"))
    }

    @Test
    fun backButtonOnlyAppearsWithNavigateBack() {
        var backs = 0
        composeRule.setContent {
            ListScreen<String>(
                title = "Users",
                load = { emptyList() },
                key = { it },
                onOpenItem = {},
                navigateBack = { backs++ },
            ) { Text(it) }
        }
        waitForOne(hasContentDescription(context.getString(R.string.genos_back)))
        composeRule.onNodeWithContentDescription(context.getString(R.string.genos_back)).performClick()
        assertEquals(1, backs)
    }
}
