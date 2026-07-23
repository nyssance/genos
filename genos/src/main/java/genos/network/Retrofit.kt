// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.network

import genos.Global
import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

private val authInterceptor =
    Interceptor { chain ->
        val request = chain.request()
        chain.proceed(
            if (Global.authToken.isBlank()) {
                request
            } else {
                request
                    .newBuilder()
                    .header(Global.authHeader, "${Global.authPrefix} ${Global.authToken}".trim())
                    .build()
            },
        )
    }

private val defaultHttpClient =
    OkHttpClient
        .Builder()
        .addInterceptor(authInterceptor)
        .build()

private val defaultJson = Json { ignoreUnknownKeys = true }

fun retrofit(
    baseUrl: String,
    client: OkHttpClient = defaultHttpClient,
    json: Json = defaultJson,
): Retrofit =
    Retrofit
        .Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType()),
        ).build()
