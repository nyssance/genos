// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
public fun WebScreen(
    title: String,
    url: String,
    modifier: Modifier = Modifier,
    navigateBack: (() -> Unit)? = null,
) {
    Screen(
        title = title,
        modifier = modifier,
        navigateBack = navigateBack,
    ) { padding ->
        Web(
            url = url,
            modifier =
                Modifier
                    .padding(padding)
                    .fillMaxSize(),
        )
    }
}
