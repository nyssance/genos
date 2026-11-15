// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

public class ListGroupScope internal constructor() {
    internal val items = mutableListOf<@Composable () -> Unit>()

    public fun item(content: @Composable () -> Unit) {
        items += content
    }
}

/**
 * Grouped rounded list, the Material 3 Expressive pattern used by Pixel Settings:
 * items sit in a rounded stack (large outer corners, small inner corners, 2dp gaps)
 * on a surfaceContainer tint. M3 publishes this as design guidance without a public
 * component, so Genos owns it. Rows are usually [ListItem], [SwitchListItem] or
 * [SelectableListItem].
 */
@Composable
public fun ListGroup(
    modifier: Modifier = Modifier,
    title: String? = null,
    builder: ListGroupScope.() -> Unit,
) {
    val scope = ListGroupScope().apply(builder)
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(2.dp)) {
        title?.let {
            Text(
                it,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 6.dp),
            )
        }
        val lastIndex = scope.items.lastIndex
        scope.items.forEachIndexed { index, item ->
            val outer = 24.dp
            val inner = 4.dp
            Surface(
                shape =
                    RoundedCornerShape(
                        topStart = if (index == 0) outer else inner,
                        topEnd = if (index == 0) outer else inner,
                        bottomStart = if (index == lastIndex) outer else inner,
                        bottomEnd = if (index == lastIndex) outer else inner,
                    ),
                color = MaterialTheme.colorScheme.surfaceContainer,
            ) {
                item()
            }
        }
    }
}
