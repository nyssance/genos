// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.genos.ui.DiscoverScreen
import com.example.genos.ui.MessageScreen
import com.example.genos.ui.SettingsScreen

@Preview(showBackground = true)
@Composable
private fun DiscoverPreview() {
    MaterialTheme {
        DiscoverScreen(open = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun MessagePreview() {
    MaterialTheme {
        MessageScreen()
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingsPreview() {
    MaterialTheme {
        SettingsScreen()
    }
}
