// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

import org.gradle.kotlin.dsl.support.serviceOf

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose)
    alias(libs.plugins.maven.publish)
}

android {
    namespace = "com.nyssance.genos"
    compileSdk = 37

    defaultConfig {
        minSdk = 34
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures.compose = true

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// Robolectric's bytecode instrumentation (ASM) cannot read JDK 26 class files yet,
// so unit tests run on a JDK 21 toolchain (auto-provisioned via foojay).
tasks.withType<Test>().configureEach {
    javaLauncher =
        serviceOf<JavaToolchainService>().launcherFor {
            languageVersion = JavaLanguageVersion.of(21)
        }
}

dependencies {
    // Compose foundation
    api(platform(libs.compose.bom))
    api(libs.activity.compose)
    api(libs.compose.icons)
    api(libs.compose.material3)
    api(libs.compose.material3.adaptive)
    api(libs.compose.material3.adaptive.layout)
    api(libs.compose.material3.adaptive.navigation3)
    api(libs.compose.material3.navigation.suite)
    api(libs.compose.tooling.preview)
    api(libs.compose.ui)
    // AndroidX architecture
    api(libs.datastore.preferences)
    api(libs.lifecycle.runtime.compose)
    api(libs.lifecycle.viewmodel.compose)
    api(libs.lifecycle.viewmodel.navigation3)
    api(libs.navigation3.runtime)
    api(libs.navigation3.ui)
    api(libs.paging.compose)
    // Kotlin ecosystem
    api(libs.serialization.json)
    implementation(libs.coroutines.android)
    // Third party
    api(libs.coil.compose)
    api(libs.coil.network.okhttp)
    api(libs.markdown.code)
    api(libs.markdown.m3)
    api(libs.media3.exoplayer)
    api(libs.media3.ui.compose)
    api(platform(libs.okhttp.bom))
    api(libs.okhttp)
    api(libs.retrofit)
    api(libs.retrofit.serialization)
    // Testing
    testImplementation(libs.coroutines.test)
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    androidTestImplementation(libs.junit)
    androidTestImplementation(libs.test.runner)
}

mavenPublishing {
    publishToMavenCentral()
    // Central releases must be signed; skipped for local dev (publishToMavenLocal) without keys
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }
    coordinates("io.github.nyssance", "genos", "3.0.0-alpha06")
    pom {
        name = "Genos"
        description = "A high-level Android application framework."
        url = "https://github.com/nyssance/genos"
        licenses {
            license {
                name = "The Apache License, Version 2.0"
                url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                distribution = "repo"
            }
        }
        developers {
            developer {
                id = "nyssance"
                name = "NY"
                email = "nyssance@gmail.com"
            }
        }
        scm {
            connection = "scm:git:git://github.com/nyssance/genos.git"
            developerConnection = "scm:git:ssh://github.com/nyssance/genos.git"
            url = "https://github.com/nyssance/genos"
        }
    }
}
