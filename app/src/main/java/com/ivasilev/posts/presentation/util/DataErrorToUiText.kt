package com.ivasilev.posts.presentation.util

import com.ivasilev.posts.R
import com.ivasilev.posts.domain.util.DataError

fun DataError.Network.toUiText(): UiText =
    UiText.StringResource(
        when (this) {
            DataError.Network.NO_INTERNET,
            DataError.Network.REQUEST_TIMEOUT,
            -> R.string.error_no_internet
            DataError.Network.NOT_FOUND -> R.string.error_not_found
            DataError.Network.SERVER_ERROR -> R.string.error_server
            DataError.Network.SERIALIZATION,
            DataError.Network.UNKNOWN,
            -> R.string.error_unknown
        },
    )
