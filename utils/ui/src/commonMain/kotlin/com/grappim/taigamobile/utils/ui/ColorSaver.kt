package com.grappim.taigamobile.utils.ui

import androidx.compose.runtime.saveable.Saver
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

/**
 * Saves a [Color] as its ARGB int, for `rememberSaveable`. Colors outside sRGB are converted to
 * sRGB on save.
 */
val ColorSaver: Saver<Color, Int> = Saver(
    save = { it.toArgb() },
    restore = { Color(it) }
)
