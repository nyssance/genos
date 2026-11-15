// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.nyssance.genos.baselineprofile

import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.uiautomator.textAsString
import androidx.test.uiautomator.uiAutomator
import org.junit.Rule
import org.junit.Test

private const val PACKAGE_NAME = "com.example.catalog"

/** Drives every catalog screen so the profile covers the Genos code each one runs. */
class BaselineProfileGenerator {
    @get:Rule
    val baselineProfileRule = BaselineProfileRule()

    @Test
    fun generate() =
        baselineProfileRule.collect(packageName = PACKAGE_NAME, includeInStartupProfile = true) {
            uiAutomator {
                startApp(PACKAGE_NAME)
                for (title in listOf("List items", "Markdown", "Settings kit")) {
                    onElement { textAsString() == title }.click()
                    onElement { contentDescription == "Back" }.click()
                }
            }
        }
}
