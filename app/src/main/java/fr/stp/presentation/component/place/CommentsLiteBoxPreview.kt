package fr.stp.presentation.component.place

import androidx.compose.runtime.Composable
import fr.stp.presentation.component.base.BaseBox
import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.preview.mockPlaceEmpty
import fr.stp.presentation.preview.mockPlaceFull
import fr.stp.presentation.preview.mockPlaceOneComment
import fr.stp.presentation.style.AppTheme

/**
 * Comments lite box preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */

/**
 * Preview - 3 comments
 */
@ComponentPreview
@Composable
fun CommentsLiteBox_Preview_Full() {
    AppTheme {
        BaseBox(
            onClick = { }
        ) {
            CommentsLiteBox(placeLite = mockPlaceFull)
        }
    }
}

/**
 * Preview - 1 comment
 */
@ComponentPreview
@Composable
fun CommentsLiteBox_Preview_One_Comment() {
    AppTheme {
        BaseBox(
            onClick = { }
        ) {
            CommentsLiteBox(placeLite = mockPlaceOneComment)
        }
    }
}

/**
 * Preview - 0 comment
 */
@ComponentPreview
@Composable
fun CommentsLiteBox_Preview_Empty() {
    AppTheme {
        BaseBox(
            onClick = { }
        ) {
            CommentsLiteBox(placeLite = mockPlaceEmpty)
        }
    }
}
