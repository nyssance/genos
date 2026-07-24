// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Long,
    val username: String,
    val firstName: String,
    val lastName: String,
    val image: String,
)

@Serializable
data class UsersResponse(
    val users: List<User>,
)

@Serializable
data class Reactions(
    val likes: Int,
    val dislikes: Int,
)

@Serializable
data class Post(
    val id: Long,
    val title: String,
    val body: String,
    val userId: Long,
    val reactions: Reactions,
    val tags: List<String>,
) {
    /** Every post gets a deterministic photo from its id. */
    val image: String get() = "https://picsum.photos/seed/post$id/900/900"
}

@Serializable
data class PostsResponse(
    val posts: List<Post>,
    val total: Int,
    val skip: Int,
    val limit: Int,
)

@Serializable
data class Comment(
    val id: Long,
    val body: String,
    val user: CommentUser,
)

@Serializable
data class CommentUser(
    val id: Long,
    val username: String,
)

@Serializable
data class CommentsResponse(
    val comments: List<Comment>,
)
