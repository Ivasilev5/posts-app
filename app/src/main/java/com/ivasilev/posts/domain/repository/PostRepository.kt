package com.ivasilev.posts.domain.repository

import com.ivasilev.posts.domain.model.Post
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.domain.util.Result

interface PostRepository {
    suspend fun getPosts(): Result<List<Post>, DataError.Network>

    suspend fun getPost(id: Int): Result<Post, DataError.Network>
}
