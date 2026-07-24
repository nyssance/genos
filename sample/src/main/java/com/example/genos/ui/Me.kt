// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.Screen

@Composable
fun MeScreen(open: (NavKey) -> Unit) =
    Screen(title = "Me") { padding ->
        Column(
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
        ) {
            ListGroup {
                item {
                    ListItem(
                        title = "Users",
                        leadingContent = { Icon(Icons.Outlined.Group, contentDescription = null) },
                        onClick = { open(Users) },
                    )
                }
                item {
                    ListItem(
                        title = "Help",
                        leadingContent = { Icon(Icons.AutoMirrored.Outlined.HelpOutline, contentDescription = null) },
                        onClick = { open(Help) },
                    )
                }
                item {
                    ListItem(
                        title = "Settings",
                        leadingContent = { Icon(Icons.Outlined.Settings, contentDescription = null) },
                        onClick = { open(Settings) },
                    )
                }
            }
        }
    }
