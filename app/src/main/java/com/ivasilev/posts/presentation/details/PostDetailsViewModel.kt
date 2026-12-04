package com.ivasilev.posts.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ivasilev.posts.domain.repository.PostRepository
import com.ivasilev.posts.domain.util.onFailure
import com.ivasilev.posts.domain.util.onSuccess
import com.ivasilev.posts.presentation.navigation.PostDetailsRoute
import com.ivasilev.posts.presentation.util.toErrorUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PostDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: PostRepository,
) : ViewModel() {
    private val postId: Int = checkNotNull(savedStateHandle[PostDetailsRoute::postId.name])

    private val _state = MutableStateFlow(PostDetailsUiState())
    val state: StateFlow<PostDetailsUiState> = _state.asStateFlow()

    init {
        loadPost()
    }

    fun onRetry() {
        if (_state.value.isLoading) return
        loadPost()
    }

    private fun loadPost() {
        _state.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            repository
                .getPost(postId)
                .onSuccess { post ->
                    _state.update { it.copy(post = post, isLoading = false) }
                }.onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.toErrorUi()) }
                }
        }
    }
}
