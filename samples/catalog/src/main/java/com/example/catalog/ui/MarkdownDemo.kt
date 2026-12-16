// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.catalog.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import genos.ui.MarkdownText
import genos.ui.Screen

private const val SAMPLE =
    """
    # MarkdownText

    The text control of the AI era: render agent output as is.

    - Material 3 typography
    - Syntax highlighted code blocks
    - Lists, quotes and tables

    ```kotlin
    @Composable
    fun UserListScreen(onOpenUser: (User) -> Unit) = ListScreen(
        title = "Users",
        load = ::usersOfPage,
        key = User::id,
        onOpenItem = onOpenUser,
    ) { user ->
        ListItem(title = user.username)
    }
    ```

    > A screen is a REST endpoint plus blanks to fill in.
    """.trimIndent()

@Composable
fun MarkdownDemoScreen(navigateBack: (() -> Unit)? = null) =
    Screen(title = "Markdown", navigateBack = navigateBack) { padding ->
        MarkdownText(
            SAMPLE,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
        )
    }
