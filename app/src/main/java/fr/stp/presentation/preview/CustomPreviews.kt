package fr.stp.presentation.preview

import androidx.compose.ui.tooling.preview.Preview
import fr.stp.presentation.style.DarkerBlueValue

/**
 * Custom previews
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */

/**
 * Screen previews
 */
@Preview(
    name = "Portrait",
    widthDp = PreviewConstants.PORTRAIT_WIDTH,
    heightDp = PreviewConstants.PORTRAIT_HEIGHT,
    showBackground = true
)
@Preview(
    name = "Landscape",
    widthDp = PreviewConstants.LANDSCAPE_WIDTH,
    heightDp = PreviewConstants.LANDSCAPE_HEIGHT,
    showBackground = true
)
annotation class ScreenPreviews

/**
 * Component preview
 */
@Preview(
    name = "Component",
    widthDp = PreviewConstants.COMPONENT_WIDTH,
    heightDp = PreviewConstants.COMPONENT_HEIGHT,
    showBackground = true,
    backgroundColor = DarkerBlueValue
)
annotation class ComponentPreview
