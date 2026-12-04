package com.ivasilev.posts.presentation.list

import com.ivasilev.posts.domain.model.Post

data class PostUi(
    val id: Int,
    val title: String,
    val preview: String,
)

fun Post.toPostUi(): PostUi =
    PostUi(
        id = id,
        title = title,
        preview = body.replace('\n', ' '),
    )
