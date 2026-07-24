// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb

import android.content.Context
import com.example.airbnb.model.Stay
import genos.Global
import kotlinx.serialization.json.Json

/**
 * Mock listings: there is no public stays API, so the sample bundles local data
 * (picsum images) and pages over it through the same framework blanks.
 */
object Stays {
    private var cache: List<Stay>? = null

    private fun all(context: Context): List<Stay> =
        cache ?: Json
            .decodeFromString<List<Stay>>(
                context.assets
                    .open("stays.json")
                    .bufferedReader()
                    .readText(),
            ).also { cache = it }

    suspend fun page(
        context: Context,
        query: String,
        category: String?,
        page: Int,
    ): List<Stay> {
        val filtered =
            all(context).filter { stay ->
                (category == null || stay.category == category) &&
                    (query.isBlank() || "${stay.title} ${stay.location}".contains(query, ignoreCase = true))
            }
        val from = (page - Global.listStartPage) * Global.listPageSize
        return filtered.drop(from).take(Global.listPageSize)
    }

    suspend fun byId(
        context: Context,
        id: Long,
    ): Stay = all(context).first { it.id == id }
}
