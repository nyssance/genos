// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import org.junit.Test

class GenosAppTest : ComposeTest() {
    // Navigation 3 saves keys reflectively, so they cannot be private.
    @Serializable
    internal data object Home : NavKey

    @Serializable
    internal data object Profile : NavKey

    @Serializable
    internal data class Detail(
        val id: Int,
    ) : NavKey

    private val tabs =
        listOf(
            Tab(Home, "Home tab", Icons.Default.Home),
            Tab(Profile, "Profile tab", Icons.Default.Person),
        )

    @Test
    fun tabsSwitchBetweenTheirOwnBackStacks() {
        composeRule.setContent {
            GenosApp(tabs = tabs) { backStack ->
                entry<Home> {
                    Button(onClick = { backStack.add(Detail(1)) }) { Text("Home screen") }
                }
                entry<Profile> { Text("Profile screen") }
                entry<Detail> { Text("Detail ${it.id}", Modifier.sharedElement("detail")) }
            }
        }
        composeRule.onNodeWithText("Home screen").performClick()
        waitForOne(hasText("Detail 1"))
        composeRule.onNodeWithText("Profile tab").performClick()
        waitForOne(hasText("Profile screen"))
        composeRule.onNodeWithText("Home tab").performClick()
        waitForOne(hasText("Detail 1"))
    }

    @Test
    fun everyDeepLinkEventNavigatesEvenForTheSameKey() {
        var deepLink by mutableStateOf<DeepLink?>(null)
        composeRule.setContent {
            GenosApp(startKey = Home, deepLink = deepLink) { backStack ->
                entry<Home> { Text("Home screen") }
                entry<Detail> {
                    Button(onClick = { backStack.removeLastOrNull() }) { Text("Detail ${it.id}") }
                }
            }
        }
        waitForOne(hasText("Home screen"))
        deepLink = DeepLink(Detail(7))
        waitForOne(hasText("Detail 7"))
        composeRule.onNodeWithText("Detail 7").performClick()
        waitForOne(hasText("Home screen"))
        deepLink = DeepLink(Detail(7))
        waitForOne(hasText("Detail 7"))
    }

    @Test
    fun sharedElementIsANoOpOutsideGenosApp() {
        composeRule.setContent { Text("Plain", Modifier.sharedElement("plain")) }
        composeRule.onNodeWithText("Plain").assertExists()
    }
}
