// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import coil3.compose.AsyncImage
import com.example.instagram.api
import com.example.instagram.model.Post
import com.example.instagram.model.User
import com.example.instagram.postsOfPage
import genos.ui.AppendError
import genos.ui.AppendLoading
import genos.ui.LoadError
import genos.ui.Loading
import genos.ui.Screen
import genos.ui.UiState
import genos.ui.rememberLoader
import genos.ui.rememberPagingItems
import genos.ui.sharedElement

/** The feed: a stories row above paged post cards. */
@Composable
fun FeedScreen(onOpenPost: (Post) -> Unit) =
    Screen(title = "Feed") { padding ->
        val usersViewModel = rememberLoader { api.users(limit = 0).users }
        val usersState by usersViewModel.uiState.collectAsStateWithLifecycle()
        val users = (usersState as? UiState.Success)?.data.orEmpty()
        val usersById = users.associateBy(User::id)
        val items = rememberPagingItems(load = { page -> postsOfPage(page) })
        when (val refresh = items.loadState.refresh) {
            LoadState.Loading -> {
                Loading()
            }

            is LoadState.Error -> {
                LoadError(refresh.error, items::retry)
            }

            is LoadState.NotLoading -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    item {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp),
                        ) {
                            items(users.size) { index ->
                                val user = users[index]
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.width(64.dp),
                                ) {
                                    AsyncImage(user.image, null, Modifier.size(56.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                                    Text(
                                        user.username,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                        }
                    }
                    items(
                        count = items.itemCount,
                        key = { index -> items[index]?.id ?: index },
                    ) { index ->
                        items[index]?.let { post ->
                            PostCard(post, usersById[post.userId], onOpenPost)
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

/** A feed post: author header, square photo, action row, likes and caption. */
@Composable
fun PostCard(
    post: Post,
    author: User?,
    onOpenPost: (Post) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(horizontal = 12.dp),
        ) {
            AsyncImage(author?.image.orEmpty(), null, Modifier.size(32.dp).clip(CircleShape), contentScale = ContentScale.Crop)
            Text(author?.username ?: "user${post.userId}", fontWeight = FontWeight.SemiBold)
        }
        AsyncImage(
            model = post.image,
            contentDescription = post.title,
            contentScale = ContentScale.Crop,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clickable { onOpenPost(post) }
                    .sharedElement("post-${post.id}"),
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(horizontal = 12.dp),
        ) {
            Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Like")
            Icon(Icons.Outlined.ChatBubbleOutline, contentDescription = "Comment")
        }
        Column(Modifier.padding(horizontal = 12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("${post.reactions.likes} likes", fontWeight = FontWeight.SemiBold)
            Text(
                post.title,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
