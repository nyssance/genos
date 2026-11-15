// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.material3.Text
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.nyssance.genos.R
import org.junit.Rule
import org.junit.Test
import java.io.IOException

class DetailScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    private fun waitForText(text: String) =
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodes(hasText(text)).fetchSemanticsNodes().size == 1
        }

    @Test
    fun loadedDataRendersTheContent() {
        composeRule.setContent {
            DetailScreen(title = "User", load = { "alice" }) { data, _ -> Text("Hello $data") }
        }
        waitForText("Hello alice")
    }

    @Test
    fun errorShowsTheMessageAndRetryRecovers() {
        var fail = true
        composeRule.setContent {
            DetailScreen(
                title = "User",
                load = { if (fail) throw IOException("offline") else "alice" },
            ) { data, _ -> Text("Hello $data") }
        }
        waitForText("offline")
        fail = false
        composeRule.onNodeWithContentDescription(context.getString(R.string.genos_retry)).performClick()
        waitForText("Hello alice")
    }
}
