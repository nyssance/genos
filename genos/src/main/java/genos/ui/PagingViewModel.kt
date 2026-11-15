// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import genos.repository.PageSource

internal class PagingViewModel<Item : Any>(
    pageSize: Int,
    load: suspend (page: Int) -> List<Item>,
) : ViewModel() {
    val items =
        Pager(PagingConfig(pageSize = pageSize)) { PageSource(load) }
            .flow
            .cachedIn(viewModelScope)

    companion object {
        fun <Item : Any> factory(
            pageSize: Int,
            load: suspend (page: Int) -> List<Item>,
        ): ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    PagingViewModel(pageSize, load)
                }
            }
    }
}
