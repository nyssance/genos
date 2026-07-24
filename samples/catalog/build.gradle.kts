// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose)
    alias(libs.plugins.serialization)
}

android {
    namespace = "com.example.catalog"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.catalog"
        minSdk = 34
        targetSdk = 37
        versionCode = 300
        versionName = "3.0.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures.compose = true

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":genos"))
    implementation(libs.compose.tooling.preview)
    debugImplementation(libs.compose.tooling)
    androidTestImplementation(libs.junit)
    androidTestImplementation(libs.test.runner)
}
