// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.paging.LoadState
import androidx.paging.compose.itemKey
import com.nyssance.genos.R

/**
 * A REST list screen is one endpoint plus blanks: `load` (endpoint), `key` (item
 * identity), `onOpenItem` (click) and `itemContent` (rendering). Paging, pull to
 * refresh, loading states and error retry are all handled by the framework.
 *
 * For custom layouts (grids etc.) compose the building blocks yourself:
 * [rememberPagingItems] for the data, [Screen] for the scaffold, and the public
 * state components ([Loading], [LoadError], [AppendLoading], [AppendError]).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <Item : Any> ListScreen(
    title: String,
    load: suspend (page: Int) -> List<Item>,
    key: (Item) -> Any,
    onOpenItem: (Item) -> Unit,
    modifier: Modifier = Modifier,
    navigateBack: (() -> Unit)? = null,
    empty: @Composable () -> Unit = {
        Text(
            text = stringResource(R.string.genos_empty),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    },
    itemContent: @Composable (Item) -> Unit,
) {
    val items = rememberPagingItems(load = load)
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    navigateBack?.let {
                        IconButton(onClick = it) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.genos_back),
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = items::refresh) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = stringResource(R.string.genos_refresh),
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = items.loadState.refresh == LoadState.Loading,
            onRefresh = items::refresh,
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(padding),
        ) {
            when (val refresh = items.loadState.refresh) {
                LoadState.Loading -> {
                    Loading()
                }

                is LoadState.Error -> {
                    LoadError(refresh.error, items::retry)
                }

                is LoadState.NotLoading -> {
                    when {
                        items.itemCount == 0 -> {
                            Centered { empty() }
                        }

                        else -> {
                            LazyColumn(modifier = Modifier.fillMaxSize()) {
                                items(
                                    count = items.itemCount,
                                    // itemKey peeks without triggering page loads and falls back to the index.
                                    key = items.itemKey(key),
                                ) { index ->
                                    items[index]?.let { value ->
                                        Box(
                                            modifier =
                                                Modifier
                                                    .fillMaxWidth()
                                                    .clickable { onOpenItem(value) },
                                        ) {
                                            itemContent(value)
                                        }
                                    }
                                    if (index < items.itemCount - 1) {
                                        HorizontalDivider()
                                    }
                                }
                                when (val append = items.loadState.append) {
                                    LoadState.Loading -> item { AppendLoading() }
                                    is LoadState.Error -> item { AppendError(append.error, items::retry) }
                                    is LoadState.NotLoading -> Unit
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
