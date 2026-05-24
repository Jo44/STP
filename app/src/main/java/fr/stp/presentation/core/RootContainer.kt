package fr.stp.presentation.core

import android.content.Intent
import android.content.IntentSender
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.feature.auth.LocalGoogleAuthLauncher
import fr.stp.presentation.navigation.NavGraph
import fr.stp.presentation.style.AppTheme
import fr.stp.presentation.style.Transparent

/**
 * Root container
 *
 * @param googleAuthLauncher (IntentSender?, (Intent?) -> Unit) -> Unit
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun RootContainer(
    googleAuthLauncher: (IntentSender?, (Intent?) -> Unit) -> Unit
) {
    // Navigation controller
    val navController = rememberNavController()
    // Background state (blur or not)
    val backgroundState = remember { BackgroundState() }
    // Theme
    AppTheme {
        // Global composition locals
        CompositionLocalProvider(
            LocalBackgroundState provides backgroundState,
            LocalGoogleAuthLauncher provides googleAuthLauncher
        ) {
            // Background image
            BackgroundImage(isBlur = backgroundState.isBlur) {
                // Transparent surface
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Transparent
                ) {
                    // Navigation
                    NavGraph(navController = navController)
                }
            }
        }
    }
}
