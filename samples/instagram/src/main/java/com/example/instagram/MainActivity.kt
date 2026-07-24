// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram

import android.os.Bundle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.instagram.ui.Explore
import com.example.instagram.ui.ExploreScreen
import com.example.instagram.ui.Feed
import com.example.instagram.ui.FeedScreen
import com.example.instagram.ui.PostDetail
import com.example.instagram.ui.PostDetailScreen
import com.example.instagram.ui.Profile
import com.example.instagram.ui.ProfileScreen
import genos.ui.GenosApp
import genos.ui.Tab
import genos.ui.activity.BaseActivity

class MainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        router()
        super.onCreate(savedInstanceState)
    }

    /** Brand palette: monochrome — black primary on white, Material components untouched. */
    @Composable
    override fun Theme(content: @Composable () -> Unit) {
        MaterialTheme(
            colorScheme =
                lightColorScheme(
                    primary = Color.Black,
                    secondary = Color.Black,
                    secondaryContainer = Color(0xFFE8E8E8),
                    onSecondaryContainer = Color.Black,
                    background = Color.White,
                    surface = Color.White,
                    surfaceContainer = Color.White,
                ),
            content = content,
        )
    }

    @Composable
    override fun Content() {
        GenosApp(
            tabs =
                listOf(
                    Tab(Feed, "Feed", Icons.Default.Home),
                    Tab(Explore, "Explore", Icons.Default.Search),
                    Tab(Profile, "Profile", Icons.Default.AccountCircle),
                ),
            deepLink = deepLink.value,
        ) { backStack ->
            entry<Feed> {
                FeedScreen { backStack.add(PostDetail(it.id)) }
            }
            entry<Explore> {
                ExploreScreen { backStack.add(PostDetail(it.id)) }
            }
            entry<Profile> {
                ProfileScreen { backStack.add(PostDetail(it.id)) }
            }
            entry<PostDetail> { key ->
                PostDetailScreen(key.id) { backStack.removeLastOrNull() }
            }
        }
    }
}
