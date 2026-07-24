// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.Screen
import genos.ui.SwitchListItem
import kotlinx.coroutines.launch

private val Context.settingsDataStore by preferencesDataStore(name = "settings")
private val notificationsEnabledKey = booleanPreferencesKey("notifications_enabled")
private val soundEnabledKey = booleanPreferencesKey("sound_enabled")

/**
 * Settings demo: grouped rounded lists (ListGroup) with switch rows bound to
 * DataStore. Long enough to show the large title collapsing on scroll.
 */
@Composable
fun SettingsScreen(navigateBack: (() -> Unit)? = null) =
    Screen(title = "Settings", navigateBack = navigateBack) { padding ->
        val context = LocalContext.current
        val coroutineScope = rememberCoroutineScope()
        val preferences by context.settingsDataStore.data.collectAsStateWithLifecycle(
            initialValue = emptyPreferences(),
        )

        fun setPreference(
            key: androidx.datastore.preferences.core.Preferences.Key<Boolean>,
            value: Boolean,
        ) {
            coroutineScope.launch {
                context.settingsDataStore.edit { it[key] = value }
            }
        }

        Column(
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            ListGroup(title = "Notifications") {
                item {
                    SwitchListItem(
                        title = "Notifications",
                        subtitle = "Allow push notifications",
                        checked = preferences[notificationsEnabledKey] ?: false,
                        onCheckedChange = { setPreference(notificationsEnabledKey, it) },
                    )
                }
                item {
                    SwitchListItem(
                        title = "Sound",
                        checked = preferences[soundEnabledKey] ?: true,
                        onCheckedChange = { setPreference(soundEnabledKey, it) },
                    )
                }
            }
            ListGroup(title = "About") {
                item { ListItem(title = "Version", value = "3.0.0") }
                item { ListItem(title = "License", value = "Apache-2.0") }
                item { ListItem(title = "Source", value = "GitHub") }
            }
        }
    }
