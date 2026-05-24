package fr.stp.presentation.component.base

import androidx.compose.runtime.Composable

import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme

/**
 * Custom button preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@ComponentPreview
@Composable
fun CustomButton_Preview() {
    AppTheme {
        CustomButton(
            text = "Sign in",
            onClick = { }
        )
    }
}
