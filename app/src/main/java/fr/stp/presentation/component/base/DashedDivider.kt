package fr.stp.presentation.component.base

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import fr.stp.presentation.style.LightGrey

/**
 * Dashed divider
 *
 * @param modifier Modifier
 * @param isVertical Boolean
 * @param color Color
 * @param thickness Dp
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun DashedDivider(
    modifier: Modifier = Modifier,
    isVertical: Boolean = false,
    color: Color = LightGrey,
    thickness: Dp = 1.dp
) {
    // Layout
    val canvasModifier = if (isVertical) {
        modifier
            .fillMaxHeight()
            .width(thickness)
    } else {
        modifier
            .fillMaxWidth()
            .height(thickness)
    }
    // Canvas
    Canvas(modifier = canvasModifier) {
        val start = if (isVertical) Offset(size.width / 2, 0f) else Offset(0f, size.height / 2)
        val end = if (isVertical) Offset(size.width / 2, size.height) else Offset(
            size.width,
            size.height / 2
        )
        drawLine(
            color = color,
            start = start,
            end = end,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f),
            strokeWidth = thickness.toPx()
        )
    }
}
