// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import genos.ui.ActionSheet
import genos.ui.Screen

@Composable
fun DiscoverScreen(open: (NavKey) -> Unit) =
    Screen(title = "Discover") { padding ->
        var showActions by remember { mutableStateOf(false) }
        var showDialog by remember { mutableStateOf(false) }

        Card(
            modifier =
                Modifier
                    .padding(padding)
                    .fillMaxWidth()
                    .padding(24.dp),
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text("Material 3 Expressive")
                Button(onClick = { showActions = true }) {
                    Text("Show actions")
                }
                Button(onClick = { open(UserGrid) }) {
                    Text("Grid list")
                }
                Button(onClick = { open(UserStaggeredGrid) }) {
                    Text("Staggered grid list")
                }
                Button(onClick = { open(UserTableDetail(1)) }) {
                    Text("Table detail")
                }
                Button(onClick = { open(Components) }) {
                    Text("Components")
                }
            }
        }

        if (showActions) {
            ActionSheet(
                title = "Actions",
                actions = listOf("Show dialog", "Dismiss"),
                onAction = { index ->
                    showActions = false
                    showDialog = index == 0
                },
                onDismiss = { showActions = false },
            )
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Genos") },
                text = { Text("Material 3 dialog") },
                confirmButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Cancel")
                    }
                },
            )
        }
    }
