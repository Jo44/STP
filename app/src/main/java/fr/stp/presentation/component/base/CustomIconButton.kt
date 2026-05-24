package fr.stp.presentation.component.base

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import fr.stp.presentation.style.ColorStyle
import fr.stp.presentation.style.DarkTransparent

/**
 * Custom icon button
 *
 * @param text String
 * @param icon ImageVector
 * @param contentDescription String
 * @param onClick () -> Unit
 * @param modifier Modifier
 * @param height Int
 * @param before Boolean
 * @param enabled Boolean
 * @param containerColor Color
 * @param contentColor Color
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CustomIconButton(
    text: String,
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Int = 48,
    before: Boolean = true,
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
            defaultElevation = 2.dp,
            pressedElevation = 1.dp,
            disabledElevation = 0.dp
        ),
        border = BorderStroke(1.dp, ColorStyle.primary),
        shape = RoundedCornerShape(5.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (before) {
                // Icon + Text
                Icon(
                    imageVector = icon,
                    contentDescription = contentDescription,
                    modifier = Modifier.size(16.dp),
                    tint = contentColor
                )
                Text(
                    text = text,
                    color = contentColor,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 8.dp)
                )
            } else {
                // Text + Icon
                Text(
                    text = text,
                    color = contentColor,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Icon(
                    imageVector = icon,
                    contentDescription = contentDescription,
                    modifier = Modifier.size(16.dp),
                    tint = contentColor
                )
            }
        }
    }
}
