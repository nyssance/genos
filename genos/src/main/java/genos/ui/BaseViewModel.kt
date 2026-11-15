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
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.transformLatest
import retrofit2.HttpException

@OptIn(ExperimentalCoroutinesApi::class)
public class BaseViewModel<Data> internal constructor(
    private val repository: IRepository<Data>,
) : ViewModel() {
    private val refreshes =
        MutableSharedFlow<Unit>(
            extraBufferCapacity = 1,
        )

    private var lastSuccess: UiState.Success<Data>? = null

    /**
     * Loading is only shown before the first data arrives; once a Success exists, every
     * reload — an explicit [refresh] or the WhileSubscribed restart when the screen is
     * revisited — keeps showing the previous data while fetching silently, instead of
     * flashing Loading and discarding it. An Error still replaces the content; a refresh
     * from the error state again starts from the previous data.
     */
    public val uiState: StateFlow<UiState<Data>> =
        refreshes
            .onStart { emit(Unit) }
            .transformLatest {
                emit(lastSuccess ?: UiState.Loading)
                try {
                    emit(UiState.Success(repository.load()).also { lastSuccess = it })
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

    public fun refresh() {
        refreshes.tryEmit(Unit)
    }

    internal companion object {
        fun <Data> factory(repository: IRepository<Data>): ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    BaseViewModel(repository)
                }
            }
    }
}
