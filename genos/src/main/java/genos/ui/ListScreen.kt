// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.nyssance.genos.R

/** List layouts, matching Genos 2's List / GridViewList / StaggeredGridViewList. */
sealed interface ListLayout {
    data object Column : ListLayout

    data class Grid(
        val columns: Int,
    ) : ListLayout

    data class StaggeredGrid(
        val columns: Int,
    ) : ListLayout
}

/**
 * A REST list screen is one endpoint plus blanks: `load` (endpoint), `key` (item
 * identity), `onOpenItem` (click) and `itemContent` (rendering). Paging, pull to
 * refresh, loading states and error retry are all handled by the framework.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <Item : Any> ListScreen(
    title: String,
    load: suspend (page: Int) -> List<Item>,
    key: (Item) -> Any,
    onOpenItem: (Item) -> Unit,
    modifier: Modifier = Modifier,
    layout: ListLayout = ListLayout.Column,
    navigateBack: (() -> Unit)? = null,
    empty: @Composable () -> Unit = {},
    itemContent: @Composable (Item) -> Unit,
) {
    val items = rememberPagingItems(load = load)
    Scaffold(
        modifier = modifier,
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
                        items.itemCount == 0 -> Centered { empty() }
                        else -> Items(items, key, onOpenItem, layout, itemContent)
                    }
                }
            }
        }
    }
}

@Composable
private fun <Item : Any> Items(
    items: LazyPagingItems<Item>,
    key: (Item) -> Any,
    onOpenItem: (Item) -> Unit,
    layout: ListLayout,
    itemContent: @Composable (Item) -> Unit,
) {
    val cell: @Composable (index: Int) -> Unit = { index ->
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
    }
    val cellKey: (index: Int) -> Any = { index -> items[index]?.let(key) ?: index }
    when (layout) {
        ListLayout.Column -> {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(count = items.itemCount, key = cellKey) { index ->
                    cell(index)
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

        is ListLayout.Grid -> {
            LazyVerticalGrid(
                columns = GridCells.Fixed(layout.columns),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(count = items.itemCount, key = cellKey) { index ->
                    cell(index)
                }
                when (val append = items.loadState.append) {
                    LoadState.Loading -> {
                        item(span = { GridItemSpan(maxLineSpan) }) { AppendLoading() }
                    }

                    is LoadState.Error -> {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            AppendError(append.error, items::retry)
                        }
                    }

                    is LoadState.NotLoading -> {
                        Unit
                    }
                }
            }
        }

        is ListLayout.StaggeredGrid -> {
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(layout.columns),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalItemSpacing = 8.dp,
            ) {
                items(count = items.itemCount, key = cellKey) { index ->
                    cell(index)
                }
                when (val append = items.loadState.append) {
                    LoadState.Loading -> {
                        item(span = StaggeredGridItemSpan.FullLine) { AppendLoading() }
                    }

                    is LoadState.Error -> {
                        item(span = StaggeredGridItemSpan.FullLine) {
                            AppendError(append.error, items::retry)
                        }
                    }

                    is LoadState.NotLoading -> {
                        Unit
                    }
                }
            }
        }
    }
}
