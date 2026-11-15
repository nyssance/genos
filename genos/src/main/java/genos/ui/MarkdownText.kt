// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mikepenz.markdown.compose.components.markdownComponents
import com.mikepenz.markdown.compose.elements.highlightedCodeBlock
import com.mikepenz.markdown.compose.elements.highlightedCodeFence
import com.mikepenz.markdown.m3.Markdown

/** Markdown text — the text control of the AI era: M3 typography with syntax-highlighted code blocks by default. */
@Composable
public fun MarkdownText(
    text: String,
    modifier: Modifier = Modifier,
) {
    Markdown(
        text,
        components =
            markdownComponents(
                codeBlock = highlightedCodeBlock,
                codeFence = highlightedCodeFence,
            ),
        modifier = modifier,
    )
}
