// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.airbnb.api
import genos.ui.DetailScreen
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.sharedElement

@Composable
fun UserDetailScreen(
    id: Long,
    navigateBack: (() -> Unit)? = null,
) = DetailScreen(
    title = "User",
    load = { api.user(id) },
    navigateBack = navigateBack,
) { user, padding ->
    Column(
        modifier =
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        // Centered profile header: avatar, display name, handle.
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AsyncImage(
                user.image,
                null,
                Modifier.sharedElement("avatar-${user.id}").size(96.dp).clip(CircleShape),
                contentScale = ContentScale.Crop,
            )
            Text(
                "${user.firstName} ${user.lastName}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                "@${user.username}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        ListGroup(title = "Profile") {
            item { ListItem(title = "ID", value = user.id.toString()) }
            item { ListItem(title = "Email", value = user.email) }
        }
    }
}
