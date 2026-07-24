// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.instagram.api
import genos.ui.DetailScreen
import genos.ui.UiState
import genos.ui.rememberLoader
import genos.ui.sharedElement

@Composable
fun PostDetailScreen(
    id: Long,
    navigateBack: (() -> Unit)? = null,
) = DetailScreen(
    title = "Post",
    load = { api.post(id) },
    navigateBack = navigateBack,
) { post, padding ->
    val commentsViewModel = rememberLoader(key = "comments-$id") { api.commentsOfPost(id).comments }
    val commentsState by commentsViewModel.uiState.collectAsStateWithLifecycle()
    Column(
        modifier =
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        AsyncImage(
            model = post.image,
            contentDescription = post.title,
            contentScale = ContentScale.Crop,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .sharedElement("post-${post.id}"),
        )
        Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("${post.reactions.likes} likes", fontWeight = FontWeight.SemiBold)
            Text(post.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(post.body)
            Text(
                post.tags.joinToString(" ") { "#$it" },
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        (commentsState as? UiState.Success)?.data?.let { comments ->
            Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Comments", fontWeight = FontWeight.SemiBold)
                comments.forEach { comment ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(comment.user.username, fontWeight = FontWeight.SemiBold)
                        Text(comment.body, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
