// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.network

import genos.Global
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.Serializable
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import okhttp3.OkHttpClient
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.http.GET

class RetrofitTest {
    @Serializable
    data class User(
        val id: Long,
        val username: String,
    )

    interface Api {
        @GET("me")
        suspend fun me(): User
    }

    private val server = MockWebServer()

    @Before
    fun setUp() {
        server.start()
    }

    @After
    fun tearDown() {
        server.close()
        Global.authToken = ""
    }

    private fun ok() = MockResponse(body = """{"id":1,"username":"emilys","unknown":true}""")

    @Test
    fun decodesJsonIgnoringUnknownKeys() =
        runTest {
            server.enqueue(ok())
            val api = retrofit(server.url("/").toString()).create(Api::class.java)
            assertEquals(User(1, "emilys"), api.me())
        }

    @Test
    fun defaultClientSendsTheGlobalToken() =
        runTest {
            server.enqueue(ok())
            server.enqueue(ok())
            val api = retrofit(server.url("/").toString()).create(Api::class.java)
            api.me()
            assertNull(server.takeRequest().headers["Authorization"])
            Global.authToken = "secret"
            api.me()
            assertEquals("Bearer secret", server.takeRequest().headers["Authorization"])
        }

    @Test
    fun callerClientIsUsedAsIs() {
        val client = OkHttpClient()
        assertSame(client, retrofit("https://example.com/", client = client).callFactory())
    }

    @Test
    fun tokenProviderIsReadPerRequest() =
        runTest {
            server.enqueue(ok())
            val api =
                retrofit(server.url("/").toString(), client = OkHttpClient(), tokenProvider = { "dynamic" })
                    .create(Api::class.java)
            api.me()
            assertEquals("Bearer dynamic", server.takeRequest().headers["Authorization"])
        }

    @Test
    fun unauthorizedRetriesOnceAfterRefresh() =
        runTest {
            var token = "expired"
            server.enqueue(MockResponse(code = 401))
            server.enqueue(ok())
            val api =
                retrofit(
                    server.url("/").toString(),
                    tokenProvider = { token },
                    onUnauthorizedRetry = {
                        token = "fresh"
                        true
                    },
                ).create(Api::class.java)
            assertEquals(User(1, "emilys"), api.me())
            assertEquals("Bearer expired", server.takeRequest().headers["Authorization"])
            assertEquals("Bearer fresh", server.takeRequest().headers["Authorization"])
        }

    @Test
    fun unauthorizedGivesUpWhenRefreshFails() =
        runTest {
            server.enqueue(MockResponse(code = 401))
            val api =
                retrofit(server.url("/").toString(), onUnauthorizedRetry = { false })
                    .create(Api::class.java)
            val failure = runCatching { api.me() }.exceptionOrNull() as HttpException
            assertEquals(401, failure.code())
            assertEquals(1, server.requestCount)
        }

    @Test
    fun unauthorizedNeverLoopsOnABrokenRefresh() =
        runTest {
            server.enqueue(MockResponse(code = 401))
            server.enqueue(MockResponse(code = 401))
            val api =
                retrofit(server.url("/").toString(), tokenProvider = { "token" }, onUnauthorizedRetry = { true })
                    .create(Api::class.java)
            val failure = runCatching { api.me() }.exceptionOrNull() as HttpException
            assertEquals(401, failure.code())
            assertEquals(2, server.requestCount)
        }
}
