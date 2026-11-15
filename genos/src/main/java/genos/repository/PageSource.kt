// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.repository

import androidx.paging.PagingSource
import androidx.paging.PagingState
import genos.Global
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException

/** Generic page-number PagingSource: a REST list endpoint only provides `(page) -> List<Item>`. */
internal class PageSource<Item : Any>(
    private val load: suspend (page: Int) -> List<Item>,
) : PagingSource<Int, Item>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Item> {
        val page = params.key ?: Global.listStartPage
        return try {
            val items = load(page)
            LoadResult.Page(
                data = items,
                prevKey = if (page == Global.listStartPage) null else page - 1,
                nextKey = if (items.isEmpty()) null else page + 1,
            )
        } catch (cause: CancellationException) {
            throw cause
        } catch (cause: Exception) {
            if ((cause as? HttpException)?.code() == 401) {
                // Paging calls load on an IO thread; onUnauthorized promises the main thread.
                withContext(Dispatchers.Main) {
                    Global.onUnauthorized()
                }
            }
            LoadResult.Error(cause)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Item>): Int? =
        state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.let { page ->
                page.prevKey?.plus(1) ?: page.nextKey?.minus(1)
            }
        }
}
