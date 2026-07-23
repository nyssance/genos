// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.runtime.Composable
import com.example.genos.model.User
import com.example.genos.usersOfPage
import genos.ui.Avatar
import genos.ui.CardListItem
import genos.ui.ListItem
import genos.ui.ListLayout
import genos.ui.ListScreen

// 一个 REST 列表界面 = 端点 + 条目标识 + 渲染 + 点击, 其余全归框架。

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
        leadingContent = { Avatar(user.image) },
    )
}

@Composable
fun UserGridScreen(
    title: String,
    navigateBack: (() -> Unit)? = null,
    onOpenUser: (User) -> Unit,
) = ListScreen(
    title = title,
    load = ::usersOfPage,
    key = User::id,
    onOpenItem = onOpenUser,
    layout = ListLayout.Grid(columns = 2),
    navigateBack = navigateBack,
) { user ->
    CardListItem(
        title = user.username,
        subtitle = "${user.firstName} ${user.lastName}",
        value = user.id.toString(),
        leadingContent = { Avatar(user.image) },
    )
}

@Composable
fun UserStaggeredGridScreen(
    title: String,
    navigateBack: (() -> Unit)? = null,
    onOpenUser: (User) -> Unit,
) = ListScreen(
    title = title,
    load = ::usersOfPage,
    key = User::id,
    onOpenItem = onOpenUser,
    layout = ListLayout.StaggeredGrid(columns = 2),
    navigateBack = navigateBack,
) { user ->
    CardListItem(
        title = user.username,
        subtitle = user.email,
        leadingContent = { Avatar(user.image) },
    )
}
