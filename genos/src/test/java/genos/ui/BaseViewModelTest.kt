// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.lifecycle.viewmodel.CreationExtras
import genos.Global
import genos.repository.IRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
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
class BaseViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        Global.onUnauthorized = {}
    }

    @Test
    fun unauthorizedErrorsInvokeTheSignInHook() =
        runTest(dispatcher) {
            var signIns = 0
            Global.onUnauthorized = { signIns++ }
            val viewModel =
                BaseViewModel<String>(
                    IRepository { throw HttpException(Response.error<String>(401, "".toResponseBody())) },
                )
            val failure =
                backgroundScope.async(UnconfinedTestDispatcher(testScheduler)) {
                    viewModel.uiState.first { it is UiState.Error }
                }
            assertTrue(failure.await() is UiState.Error)
            assertEquals(1, signIns)
        }

    @Test
    fun otherErrorsDoNotInvokeTheSignInHook() =
        runTest(dispatcher) {
            var signIns = 0
            Global.onUnauthorized = { signIns++ }
            val viewModel = BaseViewModel<String>(IRepository { error("boom") })
            val failure =
                backgroundScope.async(UnconfinedTestDispatcher(testScheduler)) {
                    viewModel.uiState.first { it is UiState.Error }
                }
            assertEquals("boom", (failure.await() as UiState.Error).cause.message)
            assertEquals(0, signIns)
        }

    @Test
    fun factoryCreatesAViewModelForTheRepository() {
        val viewModel =
            BaseViewModel
                .factory(IRepository { "data" })
                .create(BaseViewModel::class.java, CreationExtras.Empty)
        assertEquals(UiState.Loading, viewModel.uiState.value)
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

    @Test
    fun refreshKeepsPreviousDataInsteadOfLoading() =
        runTest(dispatcher) {
            var attempts = 0
            val viewModel =
                BaseViewModel(
                    IRepository {
                        attempts += 1
                        "load $attempts"
                    },
                )
            val states = mutableListOf<UiState<String>>()
            backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
                viewModel.uiState.toList(states)
            }
            advanceUntilIdle()
            assertEquals(listOf(UiState.Loading, UiState.Success("load 1")), states)

            // A reload with data on screen refreshes silently: no Loading in between.
            viewModel.refresh()
            advanceUntilIdle()
            assertEquals(
                listOf(UiState.Loading, UiState.Success("load 1"), UiState.Success("load 2")),
                states,
            )
        }
}
