// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb

import android.os.Bundle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.airbnb.ui.Explore
import com.example.airbnb.ui.ExploreScreen
import com.example.airbnb.ui.Help
import com.example.airbnb.ui.Me
import com.example.airbnb.ui.MeScreen
import com.example.airbnb.ui.Settings
import com.example.airbnb.ui.SettingsScreen
import com.example.airbnb.ui.StayDetail
import com.example.airbnb.ui.StayDetailScreen
import com.example.airbnb.ui.UserDetail
import com.example.airbnb.ui.UserDetailScreen
import com.example.airbnb.ui.Wishlists
import com.example.airbnb.ui.WishlistsScreen
import genos.ui.GenosApp
import genos.ui.Placeholder
import genos.ui.Tab
import genos.ui.WebScreen
import genos.ui.activity.BaseActivity

class MainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        router()
        super.onCreate(savedInstanceState)
    }

    /** Brand palette: coral primary on a clean light scheme, Material components untouched. */
    @Composable
    override fun Theme(content: @Composable () -> Unit) {
        MaterialTheme(
            colorScheme =
                lightColorScheme(
                    primary = Color(0xFFFF385C),
                    secondary = Color(0xFFFF385C),
                    secondaryContainer = Color(0xFFFFE8EC),
                    onSecondaryContainer = Color(0xFFFF385C),
                    background = Color.White,
                    surface = Color.White,
                    surfaceContainer = Color.White,
                ),
            content = content,
        )
    }

    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    @Composable
    override fun Content() {
        GenosApp(
            tabs =
                listOf(
                    Tab(Explore, "Explore", Icons.Default.Search),
                    Tab(Wishlists, "Wishlists", Icons.Default.Favorite),
                    Tab(Me, "Me", Icons.Default.AccountCircle),
                ),
            deepLink = deepLink.value,
        ) { backStack ->
            entry<Explore>(
                metadata =
                    ListDetailSceneStrategy.listPane(
                        detailPlaceholder = {
                            Placeholder(
                                title = "Select a stay",
                                message = "Choose a stay to view details.",
                            )
                        },
                    ),
            ) {
                ExploreScreen { backStack.add(StayDetail(it.id)) }
            }
            entry<StayDetail>(metadata = ListDetailSceneStrategy.detailPane()) { key ->
                StayDetailScreen(key.id) { backStack.removeLastOrNull() }
            }
            entry<Wishlists> {
                WishlistsScreen { backStack.add(StayDetail(it.id)) }
            }
            entry<Me> {
                MeScreen { backStack.add(it) }
            }
            entry<UserDetail> { key ->
                UserDetailScreen(key.id) { backStack.removeLastOrNull() }
            }
            entry<Help> {
                WebScreen(
                    title = "Help",
                    url = "https://developer.android.com/",
                    navigateBack = { backStack.removeLastOrNull() },
                )
            }
            entry<Settings> {
                SettingsScreen { backStack.removeLastOrNull() }
            }
        }
    }
}
