package fr.stp.presentation.component.base

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme
import fr.stp.presentation.style.LightOrange

/**
 * Dashed divider preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@ComponentPreview
@Composable
fun DashedDivider_Preview() {
    AppTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            // Horizontal Default
            DashedDivider()
            // Horizontal Custom
            DashedDivider(
                modifier = Modifier.padding(top = 16.dp),
                color = LightOrange,
                thickness = 2.dp
            )
            Row(modifier = Modifier
                .padding(top = 16.dp)
                .height(50.dp)) {
                // Vertical Default
                DashedDivider(isVertical = true)
                // Vertical Custom
                DashedDivider(
                    isVertical = true,
                    modifier = Modifier.padding(start = 16.dp),
                    color = LightOrange,
                    thickness = 2.dp
                )
            }
        }
    }
}
