// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.instagram.model.Post
import com.example.instagram.postsOfPage
import genos.ui.Screen
import genos.ui.rememberPagingItems

/** The explore grid: three columns of square photos. */
@Composable
fun ExploreScreen(onOpenPost: (Post) -> Unit) {
    val items = rememberPagingItems(load = { page -> postsOfPage(page) })
    Screen(title = "Explore") { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxSize().padding(padding),
            horizontalArrangement =
                androidx.compose.foundation.layout.Arrangement
                    .spacedBy(2.dp),
            verticalArrangement =
                androidx.compose.foundation.layout.Arrangement
                    .spacedBy(2.dp),
        ) {
            items(
                count = items.itemCount,
                key = { index -> items[index]?.id ?: index },
            ) { index ->
                items[index]?.let { post ->
                    AsyncImage(
                        model = post.image,
                        contentDescription = post.title,
                        contentScale = ContentScale.Crop,
                        modifier =
                            Modifier
                                .aspectRatio(1f)
                                .clickable { onOpenPost(post) },
                    )
                }
            }
        }
    }
}
