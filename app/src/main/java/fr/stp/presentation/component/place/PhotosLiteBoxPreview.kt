package fr.stp.presentation.component.place

import androidx.compose.runtime.Composable
import fr.stp.presentation.component.base.BaseBox
import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.preview.mockPlaceEmpty
import fr.stp.presentation.preview.mockPlaceFull
import fr.stp.presentation.preview.mockPlaceOnePhoto
import fr.stp.presentation.style.AppTheme

/**
 * Photos lite box preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */

/**
 * Preview - 3 photos
 */
@ComponentPreview
@Composable
fun PhotosLiteBox_Preview_Full() {
    AppTheme {
        BaseBox(
            onClick = { }
        ) {
            PhotosLiteBox(placeLite = mockPlaceFull)
        }
    }
}

/**
 * Preview - 1 photo
 */
@ComponentPreview
@Composable
fun PhotosLiteBox_Preview_One_Photo() {
    AppTheme {
        BaseBox(
            onClick = { }
        ) {
            PhotosLiteBox(placeLite = mockPlaceOnePhoto)
        }
    }
}

/**
 * Preview - 0 photo
 */
@ComponentPreview
@Composable
fun PhotosLiteBox_Preview_Empty() {
    AppTheme {
        BaseBox(
            onClick = { }
        ) {
            PhotosLiteBox(placeLite = mockPlaceEmpty)
        }
    }
}
