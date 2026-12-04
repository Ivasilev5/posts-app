package com.ivasilev.posts.presentation.list

import assertk.assertThat
import assertk.assertions.containsExactly
import assertk.assertions.isEmpty
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isNull
import assertk.assertions.isTrue
import com.ivasilev.posts.domain.model.Post
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.domain.util.Result
import com.ivasilev.posts.presentation.util.toErrorUi
import com.ivasilev.posts.testutil.FakePostRepository
import com.ivasilev.posts.testutil.MainDispatcherExtension
import kotlinx.coroutines.CompletableDeferred
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(MainDispatcherExtension::class)
class PostListViewModelTest {
    private val repository = FakePostRepository()

    @Test
    fun `loads posts and joins body lines into preview`() {
        repository.postsResult = Result.Success(listOf(Post(id = 1, title = "title", body = "first\nsecond")))

        val state = PostListViewModel(repository).state.value

        assertThat(state.isLoading).isFalse()
        assertThat(state.error).isNull()
        assertThat(state.posts).containsExactly(PostUi(id = 1, title = "title", preview = "first second"))
    }

    @Test
    fun `shows error when loading fails`() {
        repository.postsResult = Result.Error(DataError.Network.NO_INTERNET)

        val state = PostListViewModel(repository).state.value

        assertThat(state.isLoading).isFalse()
        assertThat(state.posts).isEmpty()
        assertThat(state.error).isEqualTo(DataError.Network.NO_INTERNET.toErrorUi())
    }

    @Test
    fun `retry after error loads posts`() {
        repository.postsResult = Result.Error(DataError.Network.SERVER_ERROR)
        val viewModel = PostListViewModel(repository)
        repository.postsResult = Result.Success(listOf(Post(id = 2, title = "title", body = "body")))

        viewModel.onRetry()

        assertThat(viewModel.state.value.error).isNull()
        assertThat(viewModel.state.value.posts).containsExactly(PostUi(id = 2, title = "title", preview = "body"))
    }

    @Test
    fun `retry while loading does not start second request`() {
        val gate = CompletableDeferred<Unit>()
        repository.gate = gate
        val viewModel = PostListViewModel(repository)

        viewModel.onRetry()

        assertThat(viewModel.state.value.isLoading).isTrue()
        assertThat(repository.getPostsCalls).isEqualTo(1)
        gate.complete(Unit)
        assertThat(viewModel.state.value.isLoading).isFalse()
    }
}
