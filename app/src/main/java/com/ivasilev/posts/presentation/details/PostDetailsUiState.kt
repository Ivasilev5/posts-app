package com.ivasilev.posts.presentation.details

import com.ivasilev.posts.domain.model.Post
import com.ivasilev.posts.presentation.util.ErrorUi

data class PostDetailsUiState(
    val post: Post? = null,
    val isLoading: Boolean = true,
    val error: ErrorUi? = null,
)
