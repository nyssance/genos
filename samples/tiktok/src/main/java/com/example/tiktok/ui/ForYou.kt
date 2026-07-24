// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.tiktok.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tiktok.CLIPS
import com.example.tiktok.Clip
import genos.ui.VideoPlayer

/** The vertical full-screen video feed; only the current page plays. */
@Composable
fun ForYouScreen() {
    val pagerState = rememberPagerState(pageCount = { CLIPS.size })
    VerticalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
        ClipPage(CLIPS[page], playing = pagerState.currentPage == page)
    }
}

@Composable
private fun ClipPage(
    clip: Clip,
    playing: Boolean,
) {
    Box(Modifier.fillMaxSize().background(Color.Black)) {
        VideoPlayer(
            url = clip.url,
            playing = playing,
            modifier = Modifier.fillMaxSize(),
        )
        // Right action rail
        Column(
            modifier = Modifier.align(Alignment.CenterEnd).padding(end = 12.dp, bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            RailAction(Icons.Filled.Favorite, clip.likes)
            RailAction(Icons.Outlined.ChatBubbleOutline, clip.comments)
            RailAction(Icons.Outlined.Share, "Share")
        }
        // Caption
        Column(
            modifier =
                Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, end = 80.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text("@${clip.author}", color = Color.White, fontWeight = FontWeight.Bold)
            Text(clip.caption, color = Color.White, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun RailAction(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.padding(4.dp))
        Text(label, color = Color.White, style = MaterialTheme.typography.labelSmall)
    }
}
