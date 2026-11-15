// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nyssance.genos.R

/**
 * A REST detail screen is one endpoint plus blanks: `load` (endpoint) and `content`
 * (rendering). Loading, error retry and refresh are handled by the framework.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
public fun <Data : Any> DetailScreen(
    title: String,
    load: suspend () -> Data,
    modifier: Modifier = Modifier,
    navigateBack: (() -> Unit)? = null,
    content: @Composable (data: Data, padding: PaddingValues) -> Unit,
) {
    val viewModel = rememberLoader(load = load)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    navigateBack?.let {
                        IconButton(onClick = it) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.genos_back),
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = viewModel::refresh) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = stringResource(R.string.genos_refresh),
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { padding ->
        when (val state = uiState) {
            UiState.Loading -> Box(Modifier.padding(padding)) { Loading() }
            is UiState.Error -> Box(Modifier.padding(padding)) { LoadError(state.cause, viewModel::refresh) }
            is UiState.Success -> content(state.data, padding)
        }
    }
}
