// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.genos.model.User
import com.example.genos.usersOfPage
import genos.ui.Avatar
import genos.ui.CardListItem
import genos.ui.ListItem
import genos.ui.ListScreen
import genos.ui.Screen
import genos.ui.rememberPagingItems
import genos.ui.sharedElement

// A REST list screen: endpoint, item identity, rendering and click — the framework owns the rest.

@Composable
fun UserListScreen(
    title: String,
    navigateBack: (() -> Unit)? = null,
    onOpenUser: (User) -> Unit,
) = ListScreen(
    title = title,
    load = ::usersOfPage,
    key = User::id,
    onOpenItem = onOpenUser,
    navigateBack = navigateBack,
) { user ->
    ListItem(
        title = user.username,
        subtitle = "${user.firstName} ${user.lastName}",
        value = user.id.toString(),
        leadingContent = { Avatar(user.image, modifier = Modifier.sharedElement("avatar-${user.id}")) },
    )
}

/**
 * Custom-layout demo: the framework provides the state machine (rememberPagingItems)
 * and the scaffold (Screen); the layout itself belongs to the app.
 */
@Composable
fun UserGridScreen(
    title: String,
    navigateBack: (() -> Unit)? = null,
    onOpenUser: (User) -> Unit,
) {
    val items = rememberPagingItems(load = ::usersOfPage)
    Screen(title = title, navigateBack = navigateBack) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(
                count = items.itemCount,
                key = { index -> items[index]?.id ?: index },
            ) { index ->
                items[index]?.let { user ->
                    Box(Modifier.clickable { onOpenUser(user) }) {
                        CardListItem(
                            title = user.username,
                            subtitle = "${user.firstName} ${user.lastName}",
                            leadingContent = { Avatar(user.image) },
                        )
                    }
                }
            }
        }
    }
}
