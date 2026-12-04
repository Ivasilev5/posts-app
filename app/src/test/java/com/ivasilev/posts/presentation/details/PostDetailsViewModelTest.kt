package com.ivasilev.posts.presentation.details

import androidx.lifecycle.SavedStateHandle
import assertk.assertThat
import assertk.assertions.containsExactly
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isNull
import com.ivasilev.posts.domain.model.Post
import com.ivasilev.posts.domain.util.DataError
import com.ivasilev.posts.domain.util.Result
import com.ivasilev.posts.presentation.util.toErrorUi
import com.ivasilev.posts.testutil.FakePostRepository
import com.ivasilev.posts.testutil.MainDispatcherExtension
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(MainDispatcherExtension::class)
class PostDetailsViewModelTest {
    private val repository = FakePostRepository()

    private fun viewModel(postId: Int) = PostDetailsViewModel(SavedStateHandle(mapOf("postId" to postId)), repository)

    @Test
    fun `loads post by id from saved state`() {
        val post = Post(id = 7, title = "title", body = "body")
        repository.postResult = Result.Success(post)

        val state = viewModel(postId = 7).state.value

        assertThat(repository.requestedPostIds).containsExactly(7)
        assertThat(state.isLoading).isFalse()
        assertThat(state.post).isEqualTo(post)
        assertThat(state.error).isNull()
    }

    @Test
    fun `shows not found error`() {
        repository.postResult = Result.Error(DataError.Network.NOT_FOUND)

        val state = viewModel(postId = 101).state.value

        assertThat(state.post).isNull()
        assertThat(state.error).isEqualTo(DataError.Network.NOT_FOUND.toErrorUi())
    }
}
