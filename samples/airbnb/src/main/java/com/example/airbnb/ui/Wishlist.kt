// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.ui

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.wishlistDataStore by preferencesDataStore(name = "wishlist")
private val productIdsKey = stringSetPreferencesKey("product_ids")

/** Wishlist persistence: a DataStore-backed set of product ids. */
object Wishlist {
    fun ids(context: Context): Flow<Set<Long>> =
        context.wishlistDataStore.data.map { preferences ->
            preferences[productIdsKey].orEmpty().map(String::toLong).toSet()
        }

    fun contains(
        context: Context,
        id: Long,
    ): Flow<Boolean> = ids(context).map { id in it }

    suspend fun toggle(
        context: Context,
        id: Long,
    ) {
        context.wishlistDataStore.edit { preferences ->
            val current = preferences[productIdsKey].orEmpty()
            val entry = id.toString()
            preferences[productIdsKey] =
                if (entry in current) current - entry else current + entry
        }
    }
}
