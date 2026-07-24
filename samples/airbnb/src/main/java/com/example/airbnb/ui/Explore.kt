// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import coil3.compose.AsyncImage
import com.example.airbnb.Stays
import com.example.airbnb.model.Stay
import genos.ui.AppendError
import genos.ui.AppendLoading
import genos.ui.Centered
import genos.ui.LoadError
import genos.ui.Loading
import genos.ui.Screen
import genos.ui.rememberPagingItems
import genos.ui.sharedElement
import kotlinx.coroutines.launch

private val CATEGORIES = listOf("Cabins", "Beach", "City", "Countryside", "Trending")

/** The explore page: search, category chips and listing cards, Airbnb-style. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(onOpenStay: (Stay) -> Unit) =
    Screen(title = "Explore") { padding ->
        val context = LocalContext.current
        var query by rememberSaveable { mutableStateOf("") }
        var category by rememberSaveable { mutableStateOf<String?>(null) }
        val items =
            rememberPagingItems(key = "$query|$category") { page ->
                Stays.page(context, query, category, page)
            }
        Column(Modifier.fillMaxSize().padding(padding)) {
            TextField(
                value = query,
                onValueChange = {
                    query = it
                    category = null
                },
                placeholder = { Text("Where to?") },
                singleLine = true,
                shape = SearchBarDefaults.inputFieldShape,
                colors =
                    TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                    ),
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            ) {
                items(CATEGORIES.size) { index ->
                    val name = CATEGORIES[index]
                    FilterChip(
                        selected = category == name,
                        onClick = { category = if (category == name) null else name },
                        label = { Text(name) },
                    )
                }
            }
            when (val refresh = items.loadState.refresh) {
                LoadState.Loading -> {
                    Loading()
                }

                is LoadState.Error -> {
                    LoadError(refresh.error, items::retry)
                }

                is LoadState.NotLoading -> {
                    if (items.itemCount == 0) {
                        Centered { Text("No stays match your search") }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(28.dp),
                            contentPadding = PaddingValues(16.dp),
                        ) {
                            items(
                                count = items.itemCount,
                                key = { index -> items[index]?.id ?: index },
                            ) { index ->
                                items[index]?.let { stay ->
                                    StayCard(stay, onOpenStay)
                                }
                            }
                            when (val append = items.loadState.append) {
                                LoadState.Loading -> item { AppendLoading() }
                                is LoadState.Error -> item { AppendError(append.error, items::retry) }
                                is LoadState.NotLoading -> Unit
                            }
                        }
                    }
                }
            }
        }
    }

/** Listing card: big photo with a wishlist heart overlay, then location, rating, price per night. */
@Composable
private fun StayCard(
    stay: Stay,
    onOpenStay: (Stay) -> Unit,
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val wishlisted by remember(stay.id) {
        Wishlist.contains(context, stay.id)
    }.collectAsState(initial = false)
    Column(
        modifier = Modifier.fillMaxWidth().clickable { onOpenStay(stay) },
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box {
            AsyncImage(
                model = stay.images.first(),
                contentDescription = stay.title,
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.25f)
                        .clip(RoundedCornerShape(16.dp))
                        .sharedElement("stay-${stay.id}"),
            )
            IconButton(
                onClick = { coroutineScope.launch { Wishlist.toggle(context, stay.id) } },
                modifier = Modifier.align(Alignment.TopEnd),
            ) {
                Icon(
                    if (wishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Wishlist",
                    tint = Color.White,
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stay.location, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.padding(end = 2.dp))
            Text("${stay.rating}")
        }
        Text(
            stay.title,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text("$${stay.pricePerNight} night", fontWeight = FontWeight.Medium)
    }
}
