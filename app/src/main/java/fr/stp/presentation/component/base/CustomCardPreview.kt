package fr.stp.presentation.component.base

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme

/**
 * Custom card preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@ComponentPreview
@Composable
fun CustomCard_Preview() {
    AppTheme {
        CustomCard(
            modifier = Modifier.fillMaxSize()
        ) {
            Text("Content")
        }
    }
}
