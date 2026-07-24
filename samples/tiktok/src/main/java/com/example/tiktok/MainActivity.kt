// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.tiktok

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.tiktok.ui.ForYouScreen
import genos.ui.activity.BaseActivity

class MainActivity : BaseActivity() {
    /** Brand palette: black immersive scheme, Material components untouched. */
    @Composable
    override fun Theme(content: @Composable () -> Unit) {
        MaterialTheme(
            colorScheme =
                darkColorScheme(
                    background = Color.Black,
                    surface = Color.Black,
                ),
            content = content,
        )
    }

    @Composable
    override fun Content() {
        ForYouScreen()
    }
}
