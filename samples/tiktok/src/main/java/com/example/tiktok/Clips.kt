// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.tiktok

/** Public test videos: Blender open movies via test-videos.co.uk, plus Google's ExoPlayer test media. */
data class Clip(
    val id: Int,
    val url: String,
    val author: String,
    val caption: String,
    val likes: String,
    val comments: String,
)

private const val TEST_VIDEOS = "https://test-videos.co.uk/vids"

val CLIPS =
    listOf(
        Clip(
            1,
            "$TEST_VIDEOS/bigbuckbunny/mp4/h264/720/Big_Buck_Bunny_720_10s_5MB.mp4",
            "blender",
            "Big Buck Bunny — the classic 🐰",
            "128K",
            "2,041",
        ),
        Clip(
            2,
            "$TEST_VIDEOS/jellyfish/mp4/h264/720/Jellyfish_720_10s_5MB.mp4",
            "oceanlife",
            "Jellyfish vibes 🪼",
            "96K",
            "1,312",
        ),
        Clip(
            3,
            "$TEST_VIDEOS/sintel/mp4/h264/720/Sintel_720_10s_5MB.mp4",
            "blender",
            "Sintel ✨",
            "87K",
            "954",
        ),
        Clip(
            4,
            "https://storage.googleapis.com/exoplayer-test-media-1/mp4/android-screens-10s.mp4",
            "android",
            "Android screens 🤖",
            "64K",
            "701",
        ),
    )
