// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.paging.testing.asSnapshot
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PagingViewModelTest {
    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun pagesAreLoadedUntilAnEmptyPage() =
        runTest {
            val viewModel =
                PagingViewModel(pageSize = 2) { page ->
                    if (page <= 2) listOf("item $page-a", "item $page-b") else emptyList()
                }
            assertEquals(
                listOf("item 1-a", "item 1-b", "item 2-a", "item 2-b"),
                viewModel.items.asSnapshot { scrollTo(index = 3) },
            )
        }
}
