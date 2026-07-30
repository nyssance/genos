// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.repository

import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.PagingState
import genos.Global
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

@OptIn(ExperimentalCoroutinesApi::class)
class PageSourceTest {
    @Before
    fun setUp() {
        // PageSource delivers Global.onUnauthorized on Dispatchers.Main.
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        Global.onUnauthorized = {}
    }

    private fun refreshParams() =
        PagingSource.LoadParams.Refresh<Int>(
            key = null,
            loadSize = Global.listPageSize,
            placeholdersEnabled = false,
        )

    @Test
    fun firstPageHasNoPreviousKey() =
        runTest {
            val source = PageSource { page -> listOf("item of page $page") }
            val result = source.load(refreshParams()) as PagingSource.LoadResult.Page
            assertEquals(listOf("item of page ${Global.listStartPage}"), result.data)
            assertEquals(null, result.prevKey)
            assertEquals(Global.listStartPage + 1, result.nextKey)
        }

    @Test
    fun emptyPageEndsPaging() =
        runTest {
            val source = PageSource<String> { emptyList() }
            val result = source.load(refreshParams()) as PagingSource.LoadResult.Page
            assertEquals(null, result.nextKey)
        }

    @Test
    fun failureReturnsError() =
        runTest {
            val source = PageSource<String> { error("network down") }
            val result = source.load(refreshParams())
            assertTrue(result is PagingSource.LoadResult.Error)
        }

    @Test
    fun unauthorizedInvokesGlobalHook() =
        runTest {
            var unauthorized = false
            Global.onUnauthorized = { unauthorized = true }
            val source =
                PageSource<String> {
                    throw HttpException(Response.error<String>(401, "".toResponseBody()))
                }
            val result = source.load(refreshParams())
            assertTrue(result is PagingSource.LoadResult.Error)
            assertTrue(unauthorized)
        }

    @Test
    fun refreshKeyIsThePageAroundTheAnchor() {
        val source = PageSource<String> { emptyList() }
        val state =
            PagingState(
                pages =
                    listOf(
                        PagingSource.LoadResult.Page(
                            data = listOf("a", "b"),
                            prevKey = null,
                            nextKey = 2,
                        ),
                    ),
                anchorPosition = 1,
                config = PagingConfig(pageSize = Global.listPageSize),
                leadingPlaceholderCount = 0,
            )
        assertEquals(1, source.getRefreshKey(state))
    }
}
