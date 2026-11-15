// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.annotation.OptIn
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.compose.ContentFrame

/**
 * Video playback as a fill-in: give it a URL and it plays (Media3 ExoPlayer with
 * the official Compose surface). The video keeps its original aspect ratio,
 * letterboxed on black; pass `contentScale` to change that. `playing` gates
 * playback so pagers can play only the current page. The player is created once
 * the composable is on screen (never leaked by an abandoned composition), pauses
 * when the lifecycle stops (background/another app), resumes with the lifecycle,
 * and is released when the composable leaves. Media3's Compose UI (`ContentFrame`)
 * is still `@UnstableApi`; the opt-in stays inside Genos.
 */
@OptIn(UnstableApi::class)
@Composable
public fun VideoPlayer(
    url: String,
    modifier: Modifier = Modifier,
    playing: Boolean = true,
    repeat: Boolean = true,
    contentScale: ContentScale = ContentScale.Fit,
) {
    val context = LocalContext.current
    var player by remember { mutableStateOf<ExoPlayer?>(null) }
    // DisposableEffect instead of remember: the player is only built once this
    // composition is applied, so an abandoned composition cannot leak it.
    DisposableEffect(url) {
        val exoPlayer =
            ExoPlayer.Builder(context).build().apply {
                setMediaItem(MediaItem.fromUri(url))
                repeatMode = if (repeat) Player.REPEAT_MODE_ONE else Player.REPEAT_MODE_OFF
                prepare()
            }
        player = exoPlayer
        onDispose {
            player = null
            exoPlayer.release()
        }
    }
    LifecycleStartEffect(player, playing) {
        player?.playWhenReady = playing
        onStopOrDispose {
            player?.pause()
        }
    }
    // ContentFrame sizes the surface to the video with contentScale and keeps a black
    // shutter over it until the first frame is rendered.
    ContentFrame(
        player = player,
        modifier = modifier.background(Color.Black),
        contentScale = contentScale,
    )
}
