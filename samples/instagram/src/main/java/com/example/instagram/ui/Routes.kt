// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram.ui

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Feed : NavKey

@Serializable
data object Explore : NavKey

@Serializable
data object Profile : NavKey

@Serializable
data class PostDetail(
    val id: Long,
) : NavKey
