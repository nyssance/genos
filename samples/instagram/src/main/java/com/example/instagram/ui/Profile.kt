// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.instagram.api
import com.example.instagram.model.Post
import genos.ui.Screen
import genos.ui.UiState
import genos.ui.rememberLoader

private const val MY_USER_ID = 5L

/** My profile: header with stats, then a three-column grid of my posts. */
@Composable
fun ProfileScreen(onOpenPost: (Post) -> Unit) =
    Screen(title = "Profile") { padding ->
        val viewModel =
            rememberLoader {
                val user = api.user(MY_USER_ID)
                val posts = api.postsOfUser(MY_USER_ID).posts
                user to posts
            }
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        (uiState as? UiState.Success)?.data?.let { (user, posts) ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                ) {
                    AsyncImage(user.image, null, Modifier.size(80.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                    ProfileStat(posts.size.toString(), "Posts")
                    ProfileStat("1,024", "Followers")
                    ProfileStat("356", "Following")
                }
                Text(
                    "${user.firstName} ${user.lastName}",
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
                Text(
                    "@${user.username}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.fillMaxSize().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    items(posts.size, key = { posts[it].id }) { index ->
                        val post = posts[index]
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

@Composable
private fun ProfileStat(
    value: String,
    label: String,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}
