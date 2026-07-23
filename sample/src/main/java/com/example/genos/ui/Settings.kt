// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItem
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import genos.ui.Screen
import kotlinx.coroutines.launch

private val Context.settingsDataStore by preferencesDataStore(name = "settings")
private val notificationsEnabledKey = booleanPreferencesKey("notifications_enabled")

@Composable
fun SettingsScreen(navigateBack: (() -> Unit)? = null) =
    Screen(
        title = "Settings",
        navigateBack = navigateBack,
    ) { padding ->
        val context = LocalContext.current
        val coroutineScope = rememberCoroutineScope()
        val preferences by context.settingsDataStore.data.collectAsStateWithLifecycle(
            initialValue = emptyPreferences(),
        )
        val notificationsEnabled = preferences[notificationsEnabledKey] ?: false

        Column(modifier = Modifier.padding(padding)) {
            ListItem(
                trailingContent = {
                    Switch(
                        checked = notificationsEnabled,
                        onCheckedChange = { enabled ->
                            coroutineScope.launch {
                                context.settingsDataStore.edit { mutablePreferences ->
                                    mutablePreferences[notificationsEnabledKey] = enabled
                                }
                            }
                        },
                    )
                },
            ) {
                Text("Notifications")
            }
        }
    }
