// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

plugins {
    alias(libs.plugins.genos.android.test)
    alias(libs.plugins.baselineprofile)
}

android {
    namespace = "com.nyssance.genos.baselineprofile"

    // Library profiles come from a sample that exercises the library (official library setup).
    targetProjectPath = ":samples:catalog"
}

dependencies {
    implementation(libs.benchmark.macro.junit4)
    implementation(libs.junit)
    implementation(libs.test.runner)
    implementation(libs.uiautomator)
}
