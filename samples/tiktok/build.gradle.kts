// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

plugins {
    alias(libs.plugins.genos.android.application.compose)
    alias(libs.plugins.serialization)
}

android {
    namespace = "com.example.tiktok"

    defaultConfig {
        applicationId = "com.example.tiktok"
        versionCode = 300
        versionName = "3.0.0"
    }
}

dependencies {
    implementation(project(":genos"))
}
