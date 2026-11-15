// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui

import androidx.navigation3.runtime.NavKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class DeepLinkTest {
    private data object Users : NavKey

    @Test
    fun theSameKeyTwiceIsTwoDistinctEvents() {
        val first = DeepLink(Users)
        val second = DeepLink(Users)
        assertEquals(first.key, second.key)
        assertNotEquals(first, second)
    }
}
