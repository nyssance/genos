// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

public sealed interface UiState<out Data> {
    public data object Loading : UiState<Nothing>

    public data class Success<Data>(
        val data: Data,
    ) : UiState<Data>

    public data class Error(
        val cause: Throwable,
    ) : UiState<Nothing>
}
