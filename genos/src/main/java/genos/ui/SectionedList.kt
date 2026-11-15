// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier

@Immutable
public data class ListSection<Item : Any>(
    val title: String,
    val items: List<Item>,
)

@Composable
@OptIn(ExperimentalFoundationApi::class)
public fun <Item : Any> SectionedList(
    sections: List<ListSection<Item>>,
    key: (Item) -> Any,
    modifier: Modifier = Modifier,
    item: @Composable (Item) -> Unit,
) {
    LazyColumn(modifier = modifier) {
        sections.forEach { section ->
            stickyHeader {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                ) {
                    androidx.compose.material3.ListItem {
                        Text(
                            text = section.title,
                            style = MaterialTheme.typography.titleSmall,
                        )
                    }
                }
            }
            items(
                items = section.items,
                key = key,
            ) { value ->
                item(value)
            }
        }
    }
}
