// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.airbnb.Stays
import com.example.airbnb.model.Stay
import genos.ui.Centered
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.Screen
import genos.ui.UiState
import genos.ui.rememberLoader

/** Saved stays, loaded from the DataStore-backed id set. */
@Composable
fun WishlistsScreen(onOpenStay: (Stay) -> Unit) =
    Screen(title = "Wishlists") { padding ->
        val context = LocalContext.current
        val ids by remember { Wishlist.ids(context) }.collectAsState(initial = null)
        when {
            ids == null -> {
                Unit
            }

            ids.orEmpty().isEmpty() -> {
                Centered { Text("Stays you save appear here") }
            }

            else -> {
                val sortedIds = ids.orEmpty().sorted()
                val viewModel =
                    rememberLoader(key = sortedIds.joinToString()) {
                        sortedIds.map { id -> Stays.byId(context, id) }
                    }
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                (uiState as? UiState.Success)?.data?.let { stays ->
                    Column(
                        Modifier
                            .padding(padding)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp),
                    ) {
                        ListGroup {
                            stays.forEach { stay ->
                                item {
                                    ListItem(
                                        title = stay.location,
                                        subtitle = "$${stay.pricePerNight} night",
                                        leadingContent = {
                                            AsyncImage(
                                                model = stay.images.first(),
                                                contentDescription = null,
                                                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)),
                                                contentScale = ContentScale.Crop,
                                            )
                                        },
                                        onClick = { onOpenStay(stay) },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
