// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.model

data class Item(
    val title: String,
    val value: String,
    val onClick: (() -> Unit)? = null,
)
