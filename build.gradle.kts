// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.android.test) apply false
    alias(libs.plugins.baselineprofile) apply false
    alias(libs.plugins.compose) apply false
    alias(libs.plugins.serialization) apply false
    alias(libs.plugins.spotless)
}

spotless {
    // Explicit roots instead of `**`: walking the whole tree reads build outputs,
    // which change every build and would invalidate the configuration cache.
    kotlin {
        target(
            "baselineprofile/src/**/*.kt",
            "build-logic/convention/src/**/*.kt",
            "genos/src/**/*.kt",
            "samples/*/src/**/*.kt",
        )
        ktlint()
    }
    kotlinGradle {
        target(
            "*.gradle.kts",
            "baselineprofile/*.gradle.kts",
            "build-logic/*.gradle.kts",
            "build-logic/convention/*.gradle.kts",
            "genos/*.gradle.kts",
            "samples/*/*.gradle.kts",
        )
        ktlint()
    }
}
