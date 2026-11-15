// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.repository

internal class HttpRepository<Data>(
    private val request: suspend () -> Data,
) : IRepository<Data> {
    override suspend fun load(): Data = request()
}
