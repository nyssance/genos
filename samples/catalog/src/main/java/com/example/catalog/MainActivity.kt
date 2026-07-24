// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.catalog

import androidx.compose.runtime.Composable
import com.example.catalog.ui.Components
import com.example.catalog.ui.ComponentsScreen
import com.example.catalog.ui.Home
import com.example.catalog.ui.HomeScreen
import com.example.catalog.ui.MarkdownDemo
import com.example.catalog.ui.MarkdownDemoScreen
import com.example.catalog.ui.SettingsKit
import com.example.catalog.ui.SettingsKitScreen
import genos.ui.GenosApp
import genos.ui.activity.BaseActivity

class MainActivity : BaseActivity() {
    @Composable
    override fun Content() {
        GenosApp(startKey = Home) { backStack ->
            entry<Home> {
                HomeScreen { backStack.add(it) }
            }
            entry<Components> {
                ComponentsScreen { backStack.removeLastOrNull() }
            }
            entry<MarkdownDemo> {
                MarkdownDemoScreen { backStack.removeLastOrNull() }
            }
            entry<SettingsKit> {
                SettingsKitScreen { backStack.removeLastOrNull() }
            }
        }
    }
}
