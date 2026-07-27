package fr.stp.presentation.component.base

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import fr.stp.domain.service.GlobalTools
import fr.stp.presentation.style.LightGrey
import fr.stp.presentation.style.Yellow

/**
 * Custom rating bar
 *
 * @param rating Float
 * @param modifier Modifier
 * @param starSize Dp
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CustomRatingBar(
    rating: Float,
    modifier: Modifier = Modifier,
    starSize: Dp = 16.dp
) {
    // Round rating to nearest half
    val roundedRating = GlobalTools.roundToNearestHalf(rating)
    // Stars
    Row(modifier = modifier) {
        for (i in 1..5) {
            val icon = when {
                i <= roundedRating -> Icons.Default.Star
                i - 0.5f <= roundedRating -> Icons.AutoMirrored.Filled.StarHalf
                else -> Icons.Default.StarOutline
            }
            val tint = when {
                i - 0.5f <= roundedRating -> Yellow
                else -> LightGrey
            }
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(starSize)
            )
        }
    }
}
