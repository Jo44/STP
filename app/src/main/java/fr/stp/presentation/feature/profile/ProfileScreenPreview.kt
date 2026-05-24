package fr.stp.presentation.feature.profile

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.compose.rememberNavController
import fr.stp.domain.model.auth.ProfileInfo
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.core.main.MainScreen
import fr.stp.presentation.preview.ScreenPreviews
import fr.stp.presentation.style.AppTheme

/**
 * Profile screen preview
 *
 * @param uiState ProfileState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun ProfileScreen_Preview(uiState: ProfileState = ProfileState.Initial) {
    // Navigation controller
    val navController = rememberNavController()
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Render screen
    AppTheme {
        BackgroundImage(
            isBlur = false,
            content = {
                MainScreen(
                    navController = navController,
                    navigateToMainScreen = { },
                    content = {
                        ProfileView(
                            isLandscape = isLandscape,
                            uiState = uiState,
                            profileInfo = ProfileInfo("Unknown", "email@domain.com", false),
                            onBugReportClick = { },
                            onLogOutClick = { }
                        )
                    }
                )
            }
        )
    }
}

/**
 * Previews
 */
@ScreenPreviews
@Composable
fun ProfileScreen_Preview_Initial() {
    ProfileScreen_Preview(ProfileState.Initial)
}

@ScreenPreviews
@Composable
fun ProfileScreen_Preview_Loading() {
    ProfileScreen_Preview(ProfileState.Loading)
}

@ScreenPreviews
@Composable
fun ProfileScreen_Preview_Success() {
    ProfileScreen_Preview(ProfileState.Success("Informations have been successfully loaded"))
}

@ScreenPreviews
@Composable
fun ProfileScreen_Preview_Error() {
    ProfileScreen_Preview(ProfileState.Error("An error has occurred"))
}
