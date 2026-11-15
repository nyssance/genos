// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Card
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

// Containers are transparent so rows inherit their host background — plain
// surfaces and ListGroup's rounded stacks alike.

@Composable
public fun ListItem(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    value: String? = null,
    leadingContent: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    ListItem(
        modifier =
            modifier.then(
                if (onClick == null) Modifier else Modifier.clickable(onClick = onClick),
            ),
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        supportingContent = subtitle?.let { { Text(it) } },
        leadingContent = leadingContent,
        trailingContent = value?.let { { Text(it) } },
    ) {
        Text(title)
    }
}

@Composable
public fun SelectableListItem(
    title: String,
    selected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    value: String? = null,
    leadingContent: (@Composable () -> Unit)? = null,
) {
    ListItem(
        modifier =
            modifier.selectable(
                selected = selected,
                onClick = onSelect,
                role = Role.Checkbox,
            ),
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        supportingContent = subtitle?.let { { Text(it) } },
        leadingContent = leadingContent,
        trailingContent = value?.let { { Text(it) } },
    ) {
        Text(title)
    }
}

/** Settings row with a trailing switch; the whole row toggles. */
@Composable
public fun SwitchListItem(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    leadingContent: (@Composable () -> Unit)? = null,
) {
    ListItem(
        modifier =
            modifier.toggleable(
                value = checked,
                onValueChange = onCheckedChange,
                role = Role.Switch,
            ),
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        supportingContent = subtitle?.let { { Text(it) } },
        leadingContent = leadingContent,
        trailingContent = { Switch(checked = checked, onCheckedChange = null) },
    ) {
        Text(title)
    }
}

@Composable
public fun CardListItem(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    value: String? = null,
    leadingContent: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    val cardModifier =
        modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    val content: @Composable ColumnScope.() -> Unit = {
        ListItem(
            supportingContent = subtitle?.let { { Text(it) } },
            leadingContent = leadingContent,
            trailingContent = value?.let { { Text(it) } },
        ) {
            Text(title)
        }
    }
    if (onClick == null) {
        Card(modifier = cardModifier, content = content)
    } else {
        Card(
            onClick = onClick,
            modifier = cardModifier,
            content = content,
        )
    }
}
