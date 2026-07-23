// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import genos.Global
import genos.repository.IRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.transformLatest
import retrofit2.HttpException

@OptIn(ExperimentalCoroutinesApi::class)
class BaseViewModel<Data>(
    private val repository: IRepository<Data>,
) : ViewModel() {
    private val refreshes =
        MutableSharedFlow<Unit>(
            extraBufferCapacity = 1,
        )

    val uiState =
        refreshes
            .onStart { emit(Unit) }
            .transformLatest {
                emit(UiState.Loading)
                try {
                    emit(UiState.Success(repository.load()))
                } catch (cause: CancellationException) {
                    throw cause
                } catch (cause: Throwable) {
                    if ((cause as? HttpException)?.code() == 401) {
                        Global.onUnauthorized()
                    }
                    emit(UiState.Error(cause))
                }
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = UiState.Loading,
            )

    fun refresh() {
        refreshes.tryEmit(Unit)
    }

    companion object {
        fun <Data> factory(repository: IRepository<Data>): ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    BaseViewModel(repository)
                }
            }
    }
}
