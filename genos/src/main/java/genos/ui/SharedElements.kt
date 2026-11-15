// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.navigation3.ui.LocalNavAnimatedContentScope

/** Provided by [GenosApp]; null outside of it. */
@OptIn(ExperimentalSharedTransitionApi::class)
internal val LocalSharedTransitionScope = compositionLocalOf<SharedTransitionScope?> { null }

/**
 * Marks this element as shared between navigation destinations: give the same [key]
 * to an element in the list entry and one in the detail entry and it flies between
 * them during the transition. Use inside GenosApp entries; a no-op elsewhere.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
public fun Modifier.sharedElement(key: Any): Modifier {
    val sharedTransitionScope = LocalSharedTransitionScope.current ?: return this
    val animatedContentScope = LocalNavAnimatedContentScope.current
    return with(sharedTransitionScope) {
        this@sharedElement.sharedElement(
            rememberSharedContentState(key),
            animatedContentScope,
        )
    }
}
