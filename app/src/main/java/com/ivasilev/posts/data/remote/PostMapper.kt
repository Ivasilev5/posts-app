package com.ivasilev.posts.data.remote

import com.ivasilev.posts.domain.model.Post

fun PostDto.toPost(): Post =
    Post(
        id = id,
        title = title,
        body = body,
    )
