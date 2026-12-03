package com.ivasilev.posts.data.repository

import com.ivasilev.posts.data.network.safeCall
import com.ivasilev.posts.data.remote.PostApi
import com.ivasilev.posts.data.remote.toPost
import com.ivasilev.posts.domain.model.Post
import com.ivasilev.posts.domain.repository.PostRepository
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.domain.util.Result
import com.ivasilev.posts.domain.util.map

class PostRepositoryImpl(
    private val api: PostApi,
) : PostRepository {
    override suspend fun getPosts(): Result<List<Post>, DataError.Network> =
        safeCall { api.getPosts() }.map { posts -> posts.map { it.toPost() } }

    override suspend fun getPost(id: Int): Result<Post, DataError.Network> =
        safeCall {
            api.getPost(id)
        }.map { it.toPost() }
}
