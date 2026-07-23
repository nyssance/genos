// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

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

dependencies {
    val composeBom = platform(libs.compose.bom)
    api(composeBom)
    api(libs.activity.compose)
    api(libs.compose.material3)
    api(libs.compose.material3.adaptive)
    api(libs.compose.material3.adaptive.layout)
    api(libs.compose.material3.adaptive.navigation3)
    api(libs.compose.material3.navigation.suite)
    api(libs.compose.icons)
    api(libs.compose.ui)
    api(libs.lifecycle.runtime.compose)
    api(libs.lifecycle.viewmodel.compose)
    api(libs.lifecycle.viewmodel.navigation3)
    api(libs.navigation3.runtime)
    api(libs.navigation3.ui)
    api(libs.paging.compose)
    api(libs.coil.compose)
    api(libs.coil.network.okhttp)
    api(libs.datastore.preferences)
    api(libs.serialization.json)
    api(platform(libs.okhttp.bom))
    api(libs.okhttp)
    api(libs.retrofit)
    api(libs.retrofit.serialization)
    implementation(libs.coroutines.android)
    testImplementation(libs.junit)
    testImplementation(libs.coroutines.test)
    androidTestImplementation(libs.junit)
    androidTestImplementation(libs.test.runner)
}

mavenPublishing {
    publishToMavenCentral()
    // Central 正式发布需要签名; 本地开发(publishToMavenLocal)没配密钥时跳过
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }
    coordinates("io.github.nyssance", "genos", "3.0.0-alpha01")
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
