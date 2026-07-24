// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.catalog.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.Screen

/** The component catalog: Material You dynamic color is the app's theme (framework default). */
@Composable
fun HomeScreen(open: (NavKey) -> Unit) =
    Screen(title = "Genos Catalog") { padding ->
        Column(
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
        ) {
            ListGroup(title = "Components") {
                item { ListItem(title = "List items", onClick = { open(Components) }) }
                item { ListItem(title = "Markdown", onClick = { open(MarkdownDemo) }) }
                item { ListItem(title = "Settings kit", onClick = { open(SettingsKit) }) }
            }
        }
    }
