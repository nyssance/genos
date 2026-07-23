// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos

import android.os.Bundle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.Composable
import com.example.genos.ui.Components
import com.example.genos.ui.ComponentsScreen
import com.example.genos.ui.Discover
import com.example.genos.ui.DiscoverScreen
import com.example.genos.ui.Help
import com.example.genos.ui.Home
import com.example.genos.ui.Me
import com.example.genos.ui.MeScreen
import com.example.genos.ui.Message
import com.example.genos.ui.MessageScreen
import com.example.genos.ui.Settings
import com.example.genos.ui.SettingsScreen
import com.example.genos.ui.UserDetail
import com.example.genos.ui.UserDetailScreen
import com.example.genos.ui.UserGrid
import com.example.genos.ui.UserGridScreen
import com.example.genos.ui.UserListScreen
import com.example.genos.ui.UserStaggeredGrid
import com.example.genos.ui.UserStaggeredGridScreen
import com.example.genos.ui.UserTableDetail
import com.example.genos.ui.UserTableDetailScreen
import com.example.genos.ui.Users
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

    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    @Composable
    override fun Content() {
        GenosApp(
            tabs =
                listOf(
                    Tab(Home, "Home", Icons.Default.Home),
                    Tab(Discover, "Discover", Icons.Default.Explore),
                    Tab(Message, "Messages", Icons.Default.Mail),
                    Tab(Me, "Me", Icons.Default.AccountCircle),
                ),
            deepLink = deepLink.value,
        ) { backStack ->
            entry<Home>(
                metadata =
                    ListDetailSceneStrategy.listPane(
                        detailPlaceholder = {
                            Placeholder(
                                title = "Select a user",
                                message = "Choose a user to view details.",
                            )
                        },
                    ),
            ) {
                UserListScreen(title = "Home") { backStack.add(UserDetail(it.id)) }
            }
            entry<UserDetail>(metadata = ListDetailSceneStrategy.detailPane()) { key ->
                UserDetailScreen(key.id) { backStack.removeLastOrNull() }
            }
            entry<Discover> {
                DiscoverScreen { backStack.add(it) }
            }
            entry<Message> {
                MessageScreen()
            }
            entry<Me> {
                MeScreen { backStack.add(it) }
            }
            entry<Users> {
                UserListScreen(
                    title = "Users",
                    navigateBack = { backStack.removeLastOrNull() },
                ) {
                    backStack.add(UserDetail(it.id))
                }
            }
            entry<UserGrid> {
                UserGridScreen(
                    title = "Grid",
                    navigateBack = { backStack.removeLastOrNull() },
                ) {
                    backStack.add(UserDetail(it.id))
                }
            }
            entry<UserStaggeredGrid> {
                UserStaggeredGridScreen(
                    title = "Staggered grid",
                    navigateBack = { backStack.removeLastOrNull() },
                ) {
                    backStack.add(UserDetail(it.id))
                }
            }
            entry<UserTableDetail> { key ->
                UserTableDetailScreen(key.id) { backStack.removeLastOrNull() }
            }
            entry<Components> {
                ComponentsScreen { backStack.removeLastOrNull() }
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
