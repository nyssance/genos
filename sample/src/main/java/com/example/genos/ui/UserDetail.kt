// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.genos.api
import genos.ui.Avatar
import genos.ui.DetailScreen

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
                .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Avatar(user.image, size = 96.dp)
        Text(user.username, fontWeight = FontWeight.Bold)
        Text("${user.firstName} ${user.lastName}")
        Text(user.email)
    }
}
