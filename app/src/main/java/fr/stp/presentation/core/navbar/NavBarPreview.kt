package fr.stp.presentation.core.navbar

import androidx.compose.runtime.Composable
import fr.stp.presentation.navigation.NavRoutes
import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme

/**
 * Navigation bar preview
 *
 * @param isLandscape Boolean
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun NavBar_Preview(isLandscape: Boolean) {
    AppTheme {
        NavBar(
            currentRoute = NavRoutes.Main.AroundMe.route,
            onNavigateToAroundMe = { },
            onNavigateToCollection = { },
            onNavigateToCommunity = { },
            onNavigateToProfile = { },
            isLandscape = isLandscape
        )
    }
}

/**
 * Preview - Portrait
 */
@ComponentPreview
@Composable
fun NavBar_Previews_Portrait() {
    NavBar_Preview(isLandscape = false)
}

/**
 * Preview - Landscape
 */
@ComponentPreview
@Composable
fun NavBar_Preview_Landscape() {
    NavBar_Preview(isLandscape = true)
}
