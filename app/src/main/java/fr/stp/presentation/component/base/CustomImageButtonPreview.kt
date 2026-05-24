package fr.stp.presentation.component.base

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import fr.stp.R

import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme

/**
 * Custom image button preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CustomImageButton_Preview(before: Boolean = true) {
    AppTheme {
        CustomImageButton(
            text = "Sign in with Google",
            image = painterResource(id = R.drawable.logo_google),
            contentDescription = "Sign in with Google",
            onClick = { },
            before = before
        )
    }
}

/**
 * Preview - Image + Text
 */
@ComponentPreview
@Composable
fun CustomImageButton_Preview_Before() {
    CustomImageButton_Preview(before = true)
}

/**
 * Preview - Text + Image
 */
@ComponentPreview
@Composable
fun CustomImageButton_Preview_After() {
    CustomImageButton_Preview(before = false)
}
