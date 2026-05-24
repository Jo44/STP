package fr.stp.presentation.component.base

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import fr.stp.presentation.style.ColorStyle
import fr.stp.presentation.style.DarkTransparent

/**
 * Custom button
 *
 * @param text String
 * @param onClick () -> Unit
 * @param modifier Modifier
 * @param height Int
 * @param enabled Boolean
 * @param containerColor Color
 * @param contentColor Color
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Int = 48,
    enabled: Boolean = true,
    containerColor: Color = DarkTransparent,
    contentColor: Color = ColorStyle.primary
) {
    // Button
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(height.dp),
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            disabledContainerColor = containerColor,
            contentColor = contentColor,
            disabledContentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 1.dp,
            disabledElevation = 0.dp
        ),
        border = BorderStroke(1.dp, ColorStyle.primary),
        shape = RoundedCornerShape(5.dp)
    ) {
        // Text
        Text(
            text = text,
            color = contentColor,
            style = MaterialTheme.typography.bodySmall
        )
    }
}
