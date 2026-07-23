// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import genos.Global
import genos.repository.HttpRepository

// ViewModel 由 Navigation 3 的 rememberViewModelStoreNavEntryDecorator 作用到当前 NavEntry:
// 每个 back stack key 一份存储, 弹出即清理。同一界面有多份同类数据时才需要传 key 区分。

@Composable
fun <Item : Any> rememberPagingItems(
    key: String? = null,
    pageSize: Int = Global.listPageSize,
    load: suspend (page: Int) -> List<Item>,
): LazyPagingItems<Item> {
    val viewModel: PagingViewModel<Item> =
        viewModel(
            key = key,
            factory = PagingViewModel.factory(pageSize, load),
        )
    return viewModel.items.collectAsLazyPagingItems()
}

@Composable
fun <Data : Any> rememberLoader(
    key: String? = null,
    load: suspend () -> Data,
): BaseViewModel<Data> =
    viewModel(
        key = key,
        factory = BaseViewModel.factory(HttpRepository(load)),
    )
