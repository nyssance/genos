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

// 加载/出错态垂直可滚动: PullToRefreshBox 的下拉手势依赖可滚动子内容。

@Composable
internal fun Centered(content: @Composable () -> Unit) {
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

@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
internal fun Loading() {
    Centered {
        LoadingIndicator()
    }
}

@Composable
internal fun LoadError(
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

// 列表尾部(append)加载/失败行: 放在 lazy item 里, 禁止 fillMaxSize/嵌套滚动。

@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
internal fun AppendLoading() {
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

@Composable
internal fun AppendError(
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
