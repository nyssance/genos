// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

sealed interface UiState<out Data> {
    data object Loading : UiState<Nothing>

    data class Success<Data>(
        val data: Data,
    ) : UiState<Data>

    data class Error(
        val cause: Throwable,
    ) : UiState<Nothing>
}
