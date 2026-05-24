package fr.stp.presentation.core

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Background state
 *
 * @property isBlur Boolean
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class BackgroundState(
    isBlur: MutableState<Boolean> = mutableStateOf(false)
) {
    var isBlur by isBlur
}

/**
 * Composition local of background state
 */
val LocalBackgroundState = staticCompositionLocalOf {
    BackgroundState()
}
