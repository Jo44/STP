package fr.stp.presentation.component.place

import androidx.compose.runtime.Composable
import fr.stp.presentation.component.base.BaseBox
import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.preview.mockPlaceEmpty
import fr.stp.presentation.style.AppTheme

/**
 * Details lite box preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@ComponentPreview
@Composable
fun DetailsLiteBox_Preview() {
    AppTheme {
        BaseBox(
            onClick = { }
        ) {
            DetailsLiteBox(placeLite = mockPlaceEmpty)
        }
    }
}
