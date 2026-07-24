// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram

import com.example.instagram.model.CommentsResponse
import com.example.instagram.model.Post
import com.example.instagram.model.PostsResponse
import com.example.instagram.model.User
import com.example.instagram.model.UsersResponse
import genos.Global
import genos.network.retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

private const val BASE_URL = "https://dummyjson.com/"
val api: Api = retrofit(BASE_URL).create(Api::class.java)

interface Api {
    @GET("posts")
    suspend fun posts(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int,
    ): PostsResponse

    @GET("posts/{id}")
    suspend fun post(
        @Path("id") id: Long,
    ): Post

    @GET("posts/user/{userId}")
    suspend fun postsOfUser(
        @Path("userId") userId: Long,
    ): PostsResponse

    @GET("comments/post/{postId}")
    suspend fun commentsOfPost(
        @Path("postId") postId: Long,
    ): CommentsResponse

    @GET("users")
    suspend fun users(
        @Query("limit") limit: Int,
    ): UsersResponse

    @GET("users/{id}")
    suspend fun user(
        @Path("id") id: Long,
    ): User
}

suspend fun postsOfPage(page: Int): List<Post> =
    api
        .posts(
            limit = Global.listPageSize,
            skip = (page - Global.listStartPage) * Global.listPageSize,
        ).posts
