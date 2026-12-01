package com.example.music_app.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Screen-width breakpoints (dp).
 *   Compact  < 600   → phone portrait
 *   Medium   600–840 → phone landscape / small tablet
 *   Expanded > 840   → tablet / large screen
 */
enum class WindowWidth { Compact, Medium, Expanded }

@Composable
fun rememberWindowWidth(): WindowWidth {
    val widthDp = LocalConfiguration.current.screenWidthDp
    return when {
        widthDp < 600  -> WindowWidth.Compact
        widthDp < 840  -> WindowWidth.Medium
        else           -> WindowWidth.Expanded
    }
}

/** Adaptive horizontal content padding. */
@Composable
fun adaptiveHorizontalPadding(): Dp = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 16.dp
    WindowWidth.Medium   -> 32.dp
    WindowWidth.Expanded -> 64.dp
}

/** Adaptive vertical spacing between list sections. */
@Composable
fun adaptiveSectionSpacing(): Dp = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 20.dp
    WindowWidth.Medium   -> 28.dp
    WindowWidth.Expanded -> 36.dp
}

/** Adaptive title / heading font size. */
@Composable
fun adaptiveTitleSp(): TextUnit = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 22.sp
    WindowWidth.Medium   -> 26.sp
    WindowWidth.Expanded -> 30.sp
}

/** Adaptive section-header font size. */
@Composable
fun adaptiveSubtitleSp(): TextUnit = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 18.sp
    WindowWidth.Medium   -> 20.sp
    WindowWidth.Expanded -> 22.sp
}

/** Adaptive body / label font size. */
@Composable
fun adaptiveBodySp(): TextUnit = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 14.sp
    WindowWidth.Medium   -> 15.sp
    WindowWidth.Expanded -> 16.sp
}

/** Adaptive small/caption font size. */
@Composable
fun adaptiveCaptionSp(): TextUnit = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 12.sp
    WindowWidth.Medium   -> 13.sp
    WindowWidth.Expanded -> 14.sp
}

/** Adaptive album-art / card thumbnail size for Recently Played row. */
@Composable
fun adaptiveCardSizeDp(): Dp {
    val width = LocalConfiguration.current.screenWidthDp.dp
    return (width * 0.26f).coerceIn(90.dp, 160.dp)
}

/** Adaptive song-row thumbnail size. */
@Composable
fun adaptiveThumbnailDp(): Dp = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 48.dp
    WindowWidth.Medium   -> 56.dp
    WindowWidth.Expanded -> 64.dp
}

/** Adaptive avatar size (profile / artist). */
@Composable
fun adaptiveAvatarDp(): Dp = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 100.dp
    WindowWidth.Medium   -> 130.dp
    WindowWidth.Expanded -> 160.dp
}

/** Adaptive mini-player bar minimum height. */
@Composable
fun adaptiveMiniPlayerHeightDp(): Dp = when (rememberWindowWidth()) {
    WindowWidth.Compact  -> 64.dp
    WindowWidth.Medium   -> 72.dp
    WindowWidth.Expanded -> 80.dp
}

