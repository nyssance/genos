// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

plugins {
    alias(libs.plugins.genos.android.application.compose)
    alias(libs.plugins.serialization)
}

android {
    namespace = "com.example.airbnb"

    defaultConfig {
        applicationId = "com.example.airbnb"
        versionCode = 300
        versionName = "3.0.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
}

dependencies {
    implementation(project(":genos"))
    androidTestImplementation(libs.junit)
    androidTestImplementation(libs.test.runner)
}
