package fr.stp.presentation.component.base

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import fr.stp.presentation.style.Transparent

/**
 * Custom card
 *
 * @param modifier Modifier
 * @param shape Shape
 * @param colors CardColors
 * @param elevation CardElevation
 * @param border BorderStroke
 * @param content @Composable ColumnScope.() -> Unit
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CustomCard(
    modifier: Modifier = Modifier,
    shape: Shape = CardDefaults.shape,
    colors: CardColors = CardDefaults.cardColors(
        Transparent,
        Transparent,
        Transparent,
        Transparent
    ),
    elevation: CardElevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    border: BorderStroke = BorderStroke(0.dp, MaterialTheme.colorScheme.primary),
    content: @Composable ColumnScope.() -> Unit
) {
    // Card
    Card(
        modifier = modifier,
        shape = shape,
        colors = colors,
        border = border,
        elevation = elevation,
        content = content
    )
}
