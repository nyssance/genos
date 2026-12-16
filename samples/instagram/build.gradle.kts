// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

plugins {
    alias(libs.plugins.genos.android.application.compose)
    alias(libs.plugins.serialization)
}

android {
    namespace = "com.example.instagram"

    defaultConfig {
        applicationId = "com.example.instagram"
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

dependencies {
    implementation(project(":genos"))
}
