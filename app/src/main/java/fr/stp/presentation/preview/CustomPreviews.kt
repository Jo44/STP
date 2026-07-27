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
    name = "Phone - EN",
    locale = "en",
    widthDp = PreviewConstants.SCREEN_PHONE_WIDTH,
    heightDp = PreviewConstants.SCREEN_PHONE_HEIGHT,
    showBackground = true
)
@Preview(
    name = "Phone - FR",
    locale = "fr",
    widthDp = PreviewConstants.SCREEN_PHONE_WIDTH,
    heightDp = PreviewConstants.SCREEN_PHONE_HEIGHT,
    showBackground = true
)
@Preview(
    name = "Tablet - EN",
    locale = "en",
    widthDp = PreviewConstants.SCREEN_TABLET_WIDTH,
    heightDp = PreviewConstants.SCREEN_TABLET_HEIGHT,
    showBackground = true
)
@Preview(
    name = "Tablet - FR",
    locale = "fr",
    widthDp = PreviewConstants.SCREEN_TABLET_WIDTH,
    heightDp = PreviewConstants.SCREEN_TABLET_HEIGHT,
    showBackground = true
)
annotation class ScreenPreviews

/**
 * Component preview
 */
@Preview(
    name = "Component - EN",
    locale = "en",
    widthDp = PreviewConstants.COMPONENT_WIDTH,
    heightDp = PreviewConstants.COMPONENT_HEIGHT,
    showBackground = true,
    backgroundColor = DarkerBlueValue
)
@Preview(
    name = "Component - FR",
    locale = "fr",
    widthDp = PreviewConstants.COMPONENT_WIDTH,
    heightDp = PreviewConstants.COMPONENT_HEIGHT,
    showBackground = true,
    backgroundColor = DarkerBlueValue
)
annotation class ComponentPreview
