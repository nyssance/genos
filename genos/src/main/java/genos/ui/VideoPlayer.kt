// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.compose.PlayerSurface
import androidx.media3.ui.compose.modifiers.resizeWithContentScale
import androidx.media3.ui.compose.state.rememberPresentationState

/**
 * Video playback as a fill-in: give it a URL and it plays (Media3 ExoPlayer with
 * the official Compose surface). The video keeps its original aspect ratio,
 * letterboxed on black; pass `contentScale` to change that. `playing` gates
 * playback so pagers can play only the current page; the player is released
 * when the composable leaves.
 */
@Composable
fun VideoPlayer(
    url: String,
    modifier: Modifier = Modifier,
    playing: Boolean = true,
    repeat: Boolean = true,
    contentScale: ContentScale = ContentScale.Fit,
) {
    val context = LocalContext.current
    val player =
        remember(url) {
            ExoPlayer.Builder(context).build().apply {
                setMediaItem(MediaItem.fromUri(url))
                repeatMode = if (repeat) Player.REPEAT_MODE_ONE else Player.REPEAT_MODE_OFF
                prepare()
            }
        }
    LaunchedEffect(player, playing) {
        player.playWhenReady = playing
    }
    DisposableEffect(player) {
        onDispose { player.release() }
    }
    val presentationState = rememberPresentationState(player)
    Box(modifier.background(Color.Black), contentAlignment = Alignment.Center) {
        PlayerSurface(
            player = player,
            modifier = Modifier.resizeWithContentScale(contentScale, presentationState.videoSizeDp),
        )
        if (presentationState.coverSurface) {
            Box(Modifier.matchParentSize().background(Color.Black))
        }
    }
}
