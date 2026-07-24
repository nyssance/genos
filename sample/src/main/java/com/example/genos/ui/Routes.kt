// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// The single routing vocabulary shared by screens, deep links and REST endpoints.

@Serializable
data object Home : NavKey

@Serializable
data object Discover : NavKey

@Serializable
data object Message : NavKey

@Serializable
data object Me : NavKey

@Serializable
data object Users : NavKey

@Serializable
data object UserGrid : NavKey

@Serializable
data object UserStaggeredGrid : NavKey

@Serializable
data class UserDetail(
    val id: Long,
) : NavKey

@Serializable
data class UserTableDetail(
    val id: Long,
) : NavKey

@Serializable
data object Components : NavKey

@Serializable
data object Help : NavKey

@Serializable
data object Settings : NavKey
