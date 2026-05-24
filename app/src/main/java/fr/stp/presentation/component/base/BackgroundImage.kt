package fr.stp.presentation.component.base

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import fr.stp.R

/**
 * Background image
 *
 * @param isBlur Boolean
 * @param content @Composable BoxScope.() -> Unit
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun BackgroundImage(
    isBlur: Boolean = false,
    content: @Composable BoxScope.() -> Unit
) {
    // Determine orientation
    val configuration = LocalWindowInfo.current
    val isPortrait = configuration.containerSize.width < configuration.containerSize.height
    // Select appropriate drawable
    val backgroundImage = when {
        isPortrait && isBlur -> R.drawable.background_portrait_blur
        isPortrait -> R.drawable.background_portrait
        isBlur -> R.drawable.background_landscape_blur
        else -> R.drawable.background_landscape
    }
    // Box
    Box(modifier = Modifier.fillMaxSize()) {
        // Image
        Image(
            painter = painterResource(id = backgroundImage),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        // Content
        content()
    }
}
