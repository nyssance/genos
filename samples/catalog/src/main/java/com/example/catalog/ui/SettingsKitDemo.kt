// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.catalog.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.Screen
import genos.ui.SwitchListItem

/** ListGroup + SwitchListItem: the Pixel-style grouped settings kit. */
@Composable
fun SettingsKitScreen(navigateBack: (() -> Unit)? = null) =
    Screen(title = "Settings kit", navigateBack = navigateBack) { padding ->
        var notifications by rememberSaveable { mutableStateOf(true) }
        var sound by rememberSaveable { mutableStateOf(false) }
        Column(
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            ListGroup(title = "Switches") {
                item {
                    SwitchListItem(
                        title = "Notifications",
                        subtitle = "Allow push notifications",
                        checked = notifications,
                        onCheckedChange = { notifications = it },
                    )
                }
                item {
                    SwitchListItem(
                        title = "Sound",
                        checked = sound,
                        onCheckedChange = { sound = it },
                    )
                }
            }
            ListGroup(title = "Rows") {
                item { ListItem(title = "Value row", value = "42") }
                item { ListItem(title = "Subtitle row", subtitle = "Supporting text") }
            }
        }
    }
