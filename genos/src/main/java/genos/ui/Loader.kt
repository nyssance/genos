// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import genos.Global
import genos.repository.HttpRepository

// ViewModels are scoped to the current NavEntry by Navigation 3's
// rememberViewModelStoreNavEntryDecorator: one store per back stack key, cleared on pop.
// Pass a key only when one screen holds several data sets of the same type.

@Composable
public fun <Item : Any> rememberPagingItems(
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
public fun <Data : Any> rememberLoader(
    key: String? = null,
    load: suspend () -> Data,
): BaseViewModel<Data> =
    viewModel(
        key = key,
        factory = BaseViewModel.factory(HttpRepository(load)),
    )
