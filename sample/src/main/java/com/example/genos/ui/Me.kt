// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import genos.ui.ListItem
import genos.ui.Screen

@Composable
fun MeScreen(open: (NavKey) -> Unit) =
    Screen(title = "Me") { padding ->
        Column(modifier = Modifier.padding(padding)) {
            ListItem(
                title = "Users",
                onClick = { open(Users) },
            )
            HorizontalDivider()
            ListItem(
                title = "Help",
                onClick = { open(Help) },
            )
            HorizontalDivider()
            ListItem(
                title = "Settings",
                onClick = { open(Settings) },
            )
        }
    }
