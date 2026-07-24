// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import coil3.compose.AsyncImage
import com.example.airbnb.api
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.Screen
import genos.ui.UiState
import genos.ui.rememberLoader

/**
 * The Me tab: profile header (avatar, display name, handle — taps into the
 * detail screen) above the menu groups. The header demos rememberLoader as a
 * standalone building block on a custom page.
 */
@Composable
fun MeScreen(open: (NavKey) -> Unit) =
    Screen(title = "Me") { padding ->
        val viewModel = rememberLoader { api.user(1) }
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        Column(
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            (uiState as? UiState.Success)?.data?.let { user ->
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .clickable { open(UserDetail(user.id)) }
                            .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    AsyncImage(user.image, null, Modifier.size(64.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            "${user.firstName} ${user.lastName}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            "@${user.username}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            ListGroup {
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
