package com.ivasilev.posts.presentation.list

import com.ivasilev.posts.presentation.util.ErrorUi

data class PostListUiState(
    val posts: List<PostUi> = emptyList(),
    val isLoading: Boolean = true,
    val error: ErrorUi? = null,
)
