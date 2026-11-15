// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

plugins {
    alias(libs.plugins.genos.android.library.compose)
    alias(libs.plugins.maven.publish)
    alias(libs.plugins.serialization)
    alias(libs.plugins.baselineprofile)
    alias(libs.plugins.dokka)
    alias(libs.plugins.kover)
}

android {
    namespace = "com.nyssance.genos"
}

kotlin {
    explicitApi()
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
    testImplementation(libs.compose.ui.test.junit4)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.junit)
    testImplementation(libs.okhttp.mockwebserver)
    testImplementation(libs.paging.testing)
    testImplementation(libs.robolectric)
    debugImplementation(libs.compose.ui.test.manifest)
    androidTestImplementation(libs.compose.ui.test.junit4)
    androidTestImplementation(libs.junit)
    androidTestImplementation(libs.test.runner)
    baselineProfile(project(":baselineprofile"))
}

baselineProfile {
    filter {
        include("genos.**")
    }
}

mavenPublishing {
    publishToMavenCentral()
    // Central releases must be signed; skipped for local dev (publishToMavenLocal) without keys
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }
    coordinates("io.github.nyssance", "genos", "3.0.0-alpha08")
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
