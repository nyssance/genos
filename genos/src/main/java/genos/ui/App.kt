// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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

data class Tab(
    val key: NavKey,
    val title: String,
    val icon: ImageVector,
)

/**
 * 应用骨架: NavigationSuiteScaffold(底栏/侧栏自适应) + Navigation 3。
 * 每个 Tab 一条 NavBackStack(进程重建自动恢复), ViewModel 按 NavEntry 作用域,
 * ListDetailSceneStrategy 在宽屏自动双栏。
 * `entries` 里用 `entry<Key> { }` 声明界面, 用传入的 backStack 增删 key 即导航。
 */
@Composable
fun GenosApp(
    tabs: List<Tab>,
    modifier: Modifier = Modifier,
    deepLink: NavKey? = null,
    entries: EntryProviderScope<NavKey>.(backStack: NavBackStack<NavKey>) -> Unit,
) {
    var currentTab by rememberSaveable { mutableIntStateOf(0) }
    val backStacks = tabs.map { rememberNavBackStack(it.key) }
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

/** 单栈形态: 无底栏 app(配对/列表/详情这类线性流程)用这个重载。 */
@Composable
fun GenosApp(
    startKey: NavKey,
    modifier: Modifier = Modifier,
    deepLink: NavKey? = null,
    entries: EntryProviderScope<NavKey>.(backStack: NavBackStack<NavKey>) -> Unit,
) {
    val backStack = rememberNavBackStack(startKey)
    DeepLinkEffect(deepLink, backStack)
    GenosNavDisplay(backStack, entries, modifier)
}

@Composable
private fun DeepLinkEffect(
    deepLink: NavKey?,
    backStack: NavBackStack<NavKey>,
) {
    LaunchedEffect(deepLink) {
        if (deepLink != null && backStack.lastOrNull() != deepLink) {
            backStack.add(deepLink)
        }
    }
}

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
private fun GenosNavDisplay(
    backStack: NavBackStack<NavKey>,
    entries: EntryProviderScope<NavKey>.(backStack: NavBackStack<NavKey>) -> Unit,
    modifier: Modifier = Modifier,
) {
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
