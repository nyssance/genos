// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos

import com.example.genos.model.User
import com.example.genos.model.UsersResponse
import genos.Global
import genos.network.retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

private const val BASE_URL = "https://dummyjson.com/"
val api: Api = retrofit(BASE_URL).create(Api::class.java)

interface Api {
    @GET("users")
    suspend fun users(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int,
    ): UsersResponse

    @GET("users/{id}")
    suspend fun user(
        @Path("id") id: Long,
    ): User
}

suspend fun usersOfPage(page: Int): List<User> =
    api
        .users(
            limit = Global.listPageSize,
            skip = (page - Global.listStartPage) * Global.listPageSize,
        ).users
