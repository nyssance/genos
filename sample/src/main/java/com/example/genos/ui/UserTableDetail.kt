// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.runtime.Composable
import com.example.genos.api
import genos.model.Item
import genos.ui.DetailScreen
import genos.ui.Section
import genos.ui.TableDetail

@Composable
fun UserTableDetailScreen(
    id: Long,
    navigateBack: (() -> Unit)? = null,
) = DetailScreen(
    title = "Table detail",
    load = { api.user(id) },
    navigateBack = navigateBack,
) { user, padding ->
    TableDetail(
        sections =
            listOf(
                Section(
                    title = "Profile",
                    rows =
                        listOf(
                            Item("Username", user.username),
                            Item("Name", "${user.firstName} ${user.lastName}"),
                            Item("ID", user.id.toString()),
                        ),
                ),
                Section(
                    title = "Contact",
                    rows =
                        listOf(
                            Item("Email", user.email),
                        ),
                ),
            ),
        padding = padding,
    )
}
