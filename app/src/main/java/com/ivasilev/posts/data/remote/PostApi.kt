package com.ivasilev.posts.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

interface PostApi {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    @GET("posts/{id}")
    suspend fun getPost(
        @Path("id") id: Int,
    ): PostDto
}
