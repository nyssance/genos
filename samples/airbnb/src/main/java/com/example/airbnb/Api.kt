// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb

import com.example.airbnb.model.User
import genos.network.retrofit
import retrofit2.http.GET
import retrofit2.http.Path

private const val BASE_URL = "https://dummyjson.com/"
val api: Api = retrofit(BASE_URL).create(Api::class.java)

interface Api {
    @GET("users/{id}")
    suspend fun user(
        @Path("id") id: Long,
    ): User
}
