// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.catalog.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import genos.ui.CardListItem
import genos.ui.ListItem
import genos.ui.ListSection
import genos.ui.Screen
import genos.ui.SectionedList
import genos.ui.SelectableListItem
import genos.ui.SwitchListItem

private enum class Component {
    Default,
    Selectable,
    Switch,
    Card,
}

@Composable
fun ComponentsScreen(navigateBack: (() -> Unit)? = null) =
    Screen(
        title = "Components",
        navigateBack = navigateBack,
    ) { padding ->
        var selected by remember { mutableStateOf(false) }
        SectionedList(
            sections =
                listOf(
                    ListSection(
                        title = "List items",
                        items = Component.entries,
                    ),
                ),
            key = { it },
            modifier = Modifier.padding(padding),
        ) { item ->
            when (item) {
                Component.Default -> {
                    ListItem(
                        title = "Default",
                        subtitle = "Supporting text",
                        value = "Value",
                    )
                }

                Component.Selectable -> {
                    SelectableListItem(
                        title = "Selectable",
                        selected = selected,
                        onSelect = { selected = !selected },
                    )
                }

                Component.Switch -> {
                    SwitchListItem(
                        title = "Switch",
                        checked = selected,
                        onCheckedChange = { selected = it },
                    )
                }

                Component.Card -> {
                    CardListItem(
                        title = "Card",
                        subtitle = "Material 3 card list item",
                    )
                }
            }
        }
    }
