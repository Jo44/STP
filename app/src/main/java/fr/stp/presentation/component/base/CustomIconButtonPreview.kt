package fr.stp.presentation.component.base

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.runtime.Composable

import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme

/**
 * Custom icon button preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CustomIconButton_Preview(before: Boolean = true) {
    AppTheme {
        CustomIconButton(
            text = "Send",
            icon = Icons.AutoMirrored.Filled.Send,
            contentDescription = "Send",
            onClick = { },
            before = before
        )
    }
}

/**
 * Preview - Icon + Text
 */
@ComponentPreview
@Composable
fun CustomIconButton_Preview_Before() {
    CustomIconButton_Preview(before = true)
}

/**
 * Preview - Text + Icon
 */
@ComponentPreview
@Composable
fun CustomIconButton_Preview_After() {
    CustomIconButton_Preview(before = false)
}
