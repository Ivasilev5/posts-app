package com.ivasilev.posts.presentation.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors =
    lightColorScheme(
        primary = PrimaryLight,
        onPrimary = OnPrimaryLight,
        primaryContainer = SurfaceVariantLight,
        onPrimaryContainer = PrimaryLight,
        tertiary = AccentLight,
        background = BackgroundLight,
        onBackground = TextPrimaryLight,
        surface = SurfaceLight,
        onSurface = TextPrimaryLight,
        surfaceVariant = SurfaceVariantLight,
        onSurfaceVariant = TextSecondaryLight,
        surfaceContainerHighest = SkeletonLight,
        outline = BorderLight,
        outlineVariant = BorderLight,
        error = ErrorLight,
    )

private val DarkColors =
    darkColorScheme(
        primary = PrimaryDark,
        onPrimary = OnPrimaryDark,
        primaryContainer = SurfaceVariantDark,
        onPrimaryContainer = PrimaryDark,
        tertiary = AccentDark,
        background = BackgroundDark,
        onBackground = TextPrimaryDark,
        surface = SurfaceDark,
        onSurface = TextPrimaryDark,
        surfaceVariant = SurfaceVariantDark,
        onSurfaceVariant = TextSecondaryDark,
        surfaceContainerHighest = SkeletonDark,
        outline = BorderDark,
        outlineVariant = BorderDark,
        error = ErrorDark,
    )

@Composable
fun PostsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = PostsTypography,
        shapes = PostsShapes,
        content = content,
    )
}
