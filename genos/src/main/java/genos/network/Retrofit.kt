// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.network

import genos.Global
import kotlinx.serialization.json.Json
import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

private fun Request.withAuthHeader(token: String): Request =
    newBuilder()
        .header(Global.authHeader, "${Global.authPrefix} $token".trim())
        .build()

private fun authInterceptor(tokenProvider: () -> String?): Interceptor =
    Interceptor { chain ->
        val token = tokenProvider().orEmpty()
        chain.proceed(
            if (token.isBlank()) chain.request() else chain.request().withAuthHeader(token),
        )
    }

/**
 * Retries a 401 response once after [onUnauthorizedRetry] refreshes the token.
 * OkHttp invokes authenticators on its own dispatcher threads, so a blocking
 * refresh call is fine here.
 */
private fun refreshAuthenticator(
    tokenProvider: () -> String?,
    onUnauthorizedRetry: () -> Boolean,
): Authenticator =
    Authenticator { _, response ->
        if (response.priorResponse != null) {
            // Already retried once; give up so we never loop on a broken refresh.
            return@Authenticator null
        }
        if (!onUnauthorizedRetry()) {
            return@Authenticator null
        }
        val token = tokenProvider().orEmpty()
        if (token.isBlank()) null else response.request.withAuthHeader(token)
    }

private val defaultHttpClient =
    OkHttpClient
        .Builder()
        .addInterceptor(authInterceptor { Global.authToken })
        .build()

private val defaultJson = Json { ignoreUnknownKeys = true }

/**
 * A ready-to-use Retrofit with kotlinx.serialization and bearer auth.
 *
 * Auth is dynamic per request: [tokenProvider] is read on every call (default
 * [Global.authToken]), so updating the token needs no client rebuild. When the
 * server answers 401, [onUnauthorizedRetry] — if provided — may refresh the
 * token synchronously and return `true` to retry the request once with the new
 * token from [tokenProvider]; return `false` when refresh is impossible (e.g.
 * the session is gone). It runs on an OkHttp thread, never the main thread.
 *
 * A caller-supplied [client] is used as-is; the auth interceptor/authenticator
 * are only layered on top of it when [tokenProvider] or [onUnauthorizedRetry]
 * is passed explicitly.
 */
public fun retrofit(
    baseUrl: String,
    client: OkHttpClient? = null,
    json: Json = defaultJson,
    tokenProvider: (() -> String?)? = null,
    onUnauthorizedRetry: (() -> Boolean)? = null,
): Retrofit {
    val provider = tokenProvider ?: { Global.authToken }
    val httpClient =
        when {
            client == null && tokenProvider == null && onUnauthorizedRetry == null -> {
                defaultHttpClient
            }

            client != null && tokenProvider == null && onUnauthorizedRetry == null -> {
                client
            }

            else -> {
                val builder = client?.newBuilder() ?: OkHttpClient.Builder()
                if (client == null || tokenProvider != null) {
                    builder.addInterceptor(authInterceptor(provider))
                }
                if (onUnauthorizedRetry != null) {
                    builder.authenticator(refreshAuthenticator(provider, onUnauthorizedRetry))
                }
                builder.build()
            }
        }
    return Retrofit
        .Builder()
        .baseUrl(baseUrl)
        .client(httpClient)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType()),
        ).build()
}
