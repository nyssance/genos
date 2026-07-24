// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.catalog.ui

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Home : NavKey

@Serializable
data object Components : NavKey

@Serializable
data object MarkdownDemo : NavKey

@Serializable
data object SettingsKit : NavKey
