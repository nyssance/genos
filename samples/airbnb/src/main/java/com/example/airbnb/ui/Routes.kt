// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.ui

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// The single routing vocabulary shared by screens, deep links and REST endpoints.

@Serializable
data object Explore : NavKey

@Serializable
data object Wishlists : NavKey

@Serializable
data object Me : NavKey

@Serializable
data class StayDetail(
    val id: Long,
) : NavKey

@Serializable
data class UserDetail(
    val id: Long,
) : NavKey

@Serializable
data object Help : NavKey

@Serializable
data object Settings : NavKey
