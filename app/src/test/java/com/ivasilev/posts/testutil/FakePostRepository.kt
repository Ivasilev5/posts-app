package com.ivasilev.posts.testutil

import com.ivasilev.posts.domain.model.Post
import com.ivasilev.posts.domain.repository.PostRepository
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.domain.util.Result
import kotlinx.coroutines.CompletableDeferred

class FakePostRepository : PostRepository {
    var postsResult: Result<List<Post>, DataError.Network> = Result.Success(emptyList())
    var postResult: Result<Post, DataError.Network> = Result.Error(DataError.Network.NOT_FOUND)
    var gate: CompletableDeferred<Unit>? = null

    var getPostsCalls = 0
        private set
    val requestedPostIds = mutableListOf<Int>()

    override suspend fun getPosts(): Result<List<Post>, DataError.Network> {
        getPostsCalls++
        gate?.await()
        return postsResult
    }

    override suspend fun getPost(id: Int): Result<Post, DataError.Network> {
        requestedPostIds += id
        gate?.await()
        return postResult
    }
}
