// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import genos.ui.Placeholder
import genos.ui.Screen

@Composable
fun MessageScreen() =
    Screen(title = "Messages") { padding ->
        val pagerState = rememberPagerState(pageCount = { 3 })
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.padding(padding),
        ) { page ->
            Placeholder(
                title = "Tab ${page + 1}",
                message = "Message page ${page + 1}",
            )
        }
    }
