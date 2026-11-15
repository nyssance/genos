// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nyssance.genos.R

// Public building blocks for custom-layout screens: pair them with
// rememberPagingItems and Screen when ListScreen's column layout doesn't fit.
// Full-screen states scroll vertically because PullToRefreshBox's gesture
// needs scrollable content.

/** Fills the viewport and centers its content; the container for full-screen states. */
@Composable
public fun Centered(content: @Composable () -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        content()
    }
}

/** Full-screen loading state. */
@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
public fun Loading() {
    Centered {
        LoadingIndicator()
    }
}

/** Full-screen error state with a retry action. */
@Composable
public fun LoadError(
    cause: Throwable,
    retry: () -> Unit,
) {
    Centered {
        Text(cause.message.orEmpty())
        IconButton(onClick = retry) {
            Icon(Icons.Default.Refresh, contentDescription = stringResource(R.string.genos_retry))
        }
    }
}

// Append-phase rows live inside lazy items: no fillMaxSize, no nested scrolling.

/** Append-phase loading row for lazy layouts. */
@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
public fun AppendLoading() {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
        horizontalArrangement = Arrangement.Center,
    ) {
        LoadingIndicator()
    }
}

/** Append-phase error row with a retry action for lazy layouts. */
@Composable
public fun AppendError(
    cause: Throwable,
    retry: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(cause.message.orEmpty())
        IconButton(onClick = retry) {
            Icon(Icons.Default.Refresh, contentDescription = stringResource(R.string.genos_retry))
        }
    }
}
