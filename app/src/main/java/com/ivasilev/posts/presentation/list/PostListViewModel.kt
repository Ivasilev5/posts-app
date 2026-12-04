package com.ivasilev.posts.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ivasilev.posts.domain.repository.PostRepository
import com.ivasilev.posts.domain.util.onFailure
import com.ivasilev.posts.domain.util.onSuccess
import com.ivasilev.posts.presentation.util.toErrorUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PostListViewModel(
    private val repository: PostRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(PostListUiState())
    val state: StateFlow<PostListUiState> = _state.asStateFlow()

    init {
        loadPosts()
    }

    fun onRetry() {
        if (_state.value.isLoading) return
        loadPosts()
    }

    private fun loadPosts() {
        _state.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            repository
                .getPosts()
                .onSuccess { posts ->
                    _state.update { state ->
                        state.copy(posts = posts.map { it.toPostUi() }, isLoading = false)
                    }
                }.onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.toErrorUi()) }
                }
        }
    }
}
