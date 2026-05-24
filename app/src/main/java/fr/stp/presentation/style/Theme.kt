package fr.stp.presentation.style

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import fr.stp.presentation.core.TransparentSystemBars

/**
 * Application theme
 *
 * @param content: @Composable () -> Unit
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    // Transparent system bars
    TransparentSystemBars()
    // Material 3 theme
    MaterialTheme(
        colorScheme = ColorStyle,
        typography = TypoStyle,
        content = content
    )
}
