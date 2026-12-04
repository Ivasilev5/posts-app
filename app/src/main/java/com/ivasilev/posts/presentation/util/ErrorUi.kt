package com.ivasilev.posts.presentation.util

import androidx.annotation.DrawableRes
import com.ivasilev.posts.R
import com.ivasilev.posts.domain.util.DataError

data class ErrorUi(
    val title: UiText,
    val description: UiText?,
    @param:DrawableRes val icon: Int,
)

fun DataError.Network.toErrorUi(): ErrorUi =
    when (this) {
        DataError.Network.NO_INTERNET,
        DataError.Network.REQUEST_TIMEOUT,
        ->
            ErrorUi(
                title = toUiText(),
                description = UiText.StringResource(R.string.error_hint_connection),
                icon = R.drawable.ic_wifi_off,
            )
        else -> ErrorUi(title = toUiText(), description = null, icon = R.drawable.ic_error)
    }
