package com.ivasilev.posts.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
data object PostListRoute

@Serializable
data class PostDetailsRoute(
    val postId: Int,
)
