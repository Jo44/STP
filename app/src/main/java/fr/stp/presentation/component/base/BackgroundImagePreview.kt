package fr.stp.presentation.component.base

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import fr.stp.presentation.preview.ScreenPreviews

/**
 * Background image preview
 *
 * @param text String
 * @param isBlur Boolean
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun BackgroundImage_Preview(text: String, isBlur: Boolean = false) {
    BackgroundImage(
        isBlur = isBlur,
        content = {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Save the Place",
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(16.dp)
                )
                Text(
                    text = text,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    )
}

/**
 * Previews - No blur
 */
@ScreenPreviews
@Composable
fun BackgroundImage_Preview_NoBlur() {
    BackgroundImage_Preview(text = "No blur", isBlur = false)
}

/**
 * Previews - With blur
 */
@ScreenPreviews
@Composable
fun BackgroundImage_Preview_WithBlur() {
    BackgroundImage_Preview(text = "With blur", isBlur = true)
}
