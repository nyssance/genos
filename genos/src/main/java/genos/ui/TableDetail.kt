// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import genos.model.Item

data class Section(
    val title: String?,
    val rows: List<Item>,
)

/** Section-and-row detail, matching iOS grouped tables and Genos 2's TableViewDetail. */
@Composable
fun TableDetail(
    sections: List<Section>,
    padding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .padding(padding)
                .verticalScroll(rememberScrollState()),
    ) {
        sections.forEach { section ->
            section.title?.let {
                Text(
                    text = it,
                    modifier =
                        Modifier.padding(
                            start = 16.dp,
                            top = 24.dp,
                            end = 16.dp,
                            bottom = 8.dp,
                        ),
                    fontWeight = FontWeight.SemiBold,
                )
            }
            section.rows.forEach { row ->
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .then(
                                row.onClick?.let { Modifier.clickable(onClick = it) }
                                    ?: Modifier,
                            ).padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = row.title,
                        modifier = Modifier.weight(1f),
                    )
                    Text(row.value)
                }
                HorizontalDivider()
            }
        }
    }
}
