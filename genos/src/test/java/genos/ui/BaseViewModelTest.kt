// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import genos.repository.IRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class BaseViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun refreshRecoversAfterFailedLoad() =
        runTest(dispatcher) {
            var attempts = 0
            val viewModel =
                BaseViewModel(
                    IRepository {
                        attempts += 1
                        if (attempts == 1) {
                            error("first load failed")
                        }
                        "loaded"
                    },
                )
            val failure =
                backgroundScope.async(UnconfinedTestDispatcher(testScheduler)) {
                    viewModel.uiState.first { it is UiState.Error }
                }

            assertTrue(failure.await() is UiState.Error)

            val success =
                backgroundScope.async(UnconfinedTestDispatcher(testScheduler)) {
                    viewModel.uiState.first { it is UiState.Success }
                }
            viewModel.refresh()
            assertEquals(UiState.Success("loaded"), success.await())
        }
}
