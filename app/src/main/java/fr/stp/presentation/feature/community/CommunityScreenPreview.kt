package fr.stp.presentation.feature.community

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.compose.rememberNavController
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.core.main.MainScreen
import fr.stp.presentation.preview.ScreenPreviews
import fr.stp.presentation.style.AppTheme

/**
 * Community screen preview
 *
 * @param uiState CommunityState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CommunityScreen_Preview(uiState: CommunityState = CommunityState.Loading) {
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
                        CommunityView(
                            isLandscape = isLandscape,
                            uiState = uiState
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
fun CommunityScreen_Preview_Initial() {
    CommunityScreen_Preview(CommunityState.Initial)
}

@ScreenPreviews
@Composable
fun CommunityScreen_Preview_Loading() {
    CommunityScreen_Preview(CommunityState.Loading)
}

@ScreenPreviews
@Composable
fun CommunityScreen_Preview_Success() {
    CommunityScreen_Preview(CommunityState.Success("Mintaka44 has been successfully added"))
}

@ScreenPreviews
@Composable
fun CommunityScreen_Preview_Error() {
    CommunityScreen_Preview(CommunityState.Error("An error has occurred"))
}
