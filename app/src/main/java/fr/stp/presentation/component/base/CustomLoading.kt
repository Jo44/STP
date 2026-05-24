package fr.stp.presentation.component.base

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import fr.stp.presentation.style.LightGrey

/**
 * Custom loading
 *
 * @param modifier Modifier
 * @param color Color
 * @param strokeWidth Int
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CustomLoading(
    modifier: Modifier = Modifier,
    color: Color = LightGrey,
    strokeWidth: Int = 5
) {
    // Circular progress indicator
    CircularProgressIndicator(
        modifier = modifier,
        color = color,
        trackColor = color.copy(alpha = 0.2f),
        strokeWidth = strokeWidth.dp
    )
}
