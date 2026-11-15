// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos

import org.junit.Assert.assertEquals
import org.junit.Test

class GlobalTest {
    @Test
    fun defaultsMatchTheDocumentedConventions() {
        assertEquals("genos", Global.appScheme)
        assertEquals("Authorization", Global.authHeader)
        assertEquals("Bearer", Global.authPrefix)
        assertEquals("", Global.authToken)
        assertEquals(1, Global.listStartPage)
        assertEquals(30, Global.listPageSize)
    }
}
