// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import java.util.concurrent.atomic.AtomicLong

@Immutable
public data class Tab(
    val key: NavKey,
    val title: String,
    val icon: ImageVector,
)

/**
 * A one-shot deep-link navigation event. Every instance gets a unique [serial], so
 * delivering the same [key] again — tapping the same link twice, or after the user
 * popped the page — is a distinct event and navigates again; modeling the deep link
 * as plain NavKey state would deduplicate it.
 */
public data class DeepLink(
    val key: NavKey,
    val serial: Long = serials.getAndIncrement(),
) {
    private companion object {
        val serials = AtomicLong()
    }
}

/**
 * The app shell: NavigationSuiteScaffold (adaptive bottom bar / rail) + Navigation 3.
 * One NavBackStack per tab (restored across process death), ViewModels scoped per NavEntry,
 * ListDetailSceneStrategy renders two panes automatically on wide screens.
 * Declare screens with `entry<Key> { }` inside `entries`; navigation is adding and
 * removing keys on the provided backStack.
 *
 * `tabs` is expected to be a fixed set for the lifetime of the app shell; back stacks are
 * keyed by `Tab.key`, so reordering is safe but each key must be unique and stable.
 * A [deepLink] is appended to the currently selected tab's back stack; routing a link to
 * the tab that owns the destination is the caller's job (switch tabs before emitting it).
 */
@Composable
public fun GenosApp(
    tabs: List<Tab>,
    modifier: Modifier = Modifier,
    deepLink: DeepLink? = null,
    entries: EntryProviderScope<NavKey>.(backStack: NavBackStack<NavKey>) -> Unit,
) {
    var currentTab by rememberSaveable { mutableIntStateOf(0) }
    val backStacks = tabs.map { tab -> key(tab.key) { rememberNavBackStack(tab.key) } }
    val backStack = backStacks[currentTab]
    DeepLinkEffect(deepLink, backStack)
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            tabs.forEachIndexed { index, tab ->
                item(
                    selected = index == currentTab,
                    onClick = { currentTab = index },
                    icon = {
                        Icon(tab.icon, contentDescription = tab.title)
                    },
                    label = { Text(tab.title) },
                )
            }
        },
        modifier = modifier,
    ) {
        GenosNavDisplay(backStack, entries)
    }
}

/** Single-stack form: use this overload for tab-less linear flows (pairing/list/detail). */
@Composable
public fun GenosApp(
    startKey: NavKey,
    modifier: Modifier = Modifier,
    deepLink: DeepLink? = null,
    entries: EntryProviderScope<NavKey>.(backStack: NavBackStack<NavKey>) -> Unit,
) {
    val backStack = rememberNavBackStack(startKey)
    DeepLinkEffect(deepLink, backStack)
    GenosNavDisplay(backStack, entries, modifier)
}

@Composable
private fun DeepLinkEffect(
    deepLink: DeepLink?,
    backStack: NavBackStack<NavKey>,
) {
    // Keyed on the event, not the key: every DeepLink instance has a fresh serial, so an
    // equal NavKey delivered again still restarts the effect and navigates.
    LaunchedEffect(deepLink) {
        if (deepLink != null && backStack.lastOrNull() != deepLink.key) {
            backStack.add(deepLink.key)
        }
    }
}

@OptIn(ExperimentalMaterial3AdaptiveApi::class, ExperimentalSharedTransitionApi::class)
@Composable
private fun GenosNavDisplay(
    backStack: NavBackStack<NavKey>,
    entries: EntryProviderScope<NavKey>.(backStack: NavBackStack<NavKey>) -> Unit,
    modifier: Modifier = Modifier,
) {
    SharedTransitionLayout {
        CompositionLocalProvider(LocalSharedTransitionScope provides this) {
            NavDisplay(
                backStack = backStack,
                modifier = modifier,
                onBack = { backStack.removeLastOrNull() },
                entryDecorators =
                    listOf(
                        rememberSaveableStateHolderNavEntryDecorator(),
                        rememberViewModelStoreNavEntryDecorator(),
                    ),
                sceneStrategies = listOf(rememberListDetailSceneStrategy<NavKey>()),
                entryProvider =
                    entryProvider {
                        entries(backStack)
                    },
            )
        }
    }
}
