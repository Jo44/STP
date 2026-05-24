package fr.stp.presentation.core.main

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import fr.stp.presentation.core.navbar.NavBar
import fr.stp.presentation.navigation.NavRoutes

/**
 * Main screen
 *
 * @param navController NavHostController
 * @param navigateToMainScreen (String) -> Unit
 * @param content @Composable () -> Unit
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun MainScreen(
    navController: NavHostController,
    navigateToMainScreen: (String) -> Unit,
    content: @Composable () -> Unit
) {
    // Current route
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route?.split("?")?.firstOrNull()
        ?: NavRoutes.Main.AroundMe.route
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Based on the device orientation
    if (isLandscape) {
        // Landscape layout
        Row(modifier = Modifier.fillMaxSize()) {
            // Main content on the left
            Box(modifier = Modifier.weight(1f)) {
                content()
            }
            // Navigation bar on the right
            if (currentRoute in NavRoutes.Main.navBarRoutes) {
                NavBar(
                    currentRoute = currentRoute,
                    isLandscape = true,
                    onNavigateToAroundMe = { navigateToMainScreen(NavRoutes.Main.AroundMe.route) },
                    onNavigateToCollection = { navigateToMainScreen(NavRoutes.Main.Collection.route) },
                    onNavigateToCommunity = { navigateToMainScreen(NavRoutes.Main.Community.route) },
                    onNavigateToProfile = { navigateToMainScreen(NavRoutes.Main.Profile.route) }
                )
            }
        }
    } else {
        // Portrait layout
        Column(modifier = Modifier.fillMaxSize()) {
            // Main content on the top
            Box(modifier = Modifier.weight(1f)) {
                content()
            }
            // Navigation bar on the bottom
            if (currentRoute in NavRoutes.Main.navBarRoutes) {
                NavBar(
                    currentRoute = currentRoute,
                    isLandscape = false,
                    onNavigateToAroundMe = { navigateToMainScreen(NavRoutes.Main.AroundMe.route) },
                    onNavigateToCollection = { navigateToMainScreen(NavRoutes.Main.Collection.route) },
                    onNavigateToCommunity = { navigateToMainScreen(NavRoutes.Main.Community.route) },
                    onNavigateToProfile = { navigateToMainScreen(NavRoutes.Main.Profile.route) }
                )
            }
        }
    }
}
