package com.ivasilev.posts.presentation.util

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

sealed interface UiText {
    data class StringResource(
        @param:StringRes val id: Int,
    ) : UiText

    @Composable
    fun asString(): String =
        when (this) {
            is StringResource -> stringResource(id)
        }

    fun asString(context: Context): String =
        when (this) {
            is StringResource -> context.getString(id)
        }
}
