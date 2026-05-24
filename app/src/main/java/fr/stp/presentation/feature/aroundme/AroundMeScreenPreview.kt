package fr.stp.presentation.feature.aroundme

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.compose.rememberNavController
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.core.main.MainScreen
import fr.stp.presentation.preview.ScreenPreviews
import fr.stp.presentation.style.AppTheme

/**
 * Around Me screen preview
 *
 * @param uiState AroundMeState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun AroundMeScreen_Preview(uiState: AroundMeState = AroundMeState()) {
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
                        AroundMeView(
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
fun AroundMeScreen_Preview_Initial() {
    AroundMeScreen_Preview(AroundMeState())
}

@ScreenPreviews
@Composable
fun AroundMeScreen_Preview_Loading() {
    AroundMeScreen_Preview(AroundMeState(isLoadingMap = true))
}

@ScreenPreviews
@Composable
fun AroundMeScreen_Preview_Message() {
    AroundMeScreen_Preview(AroundMeState(message = "Signed in : Jo44"))
}

@ScreenPreviews
@Composable
fun AroundMeScreen_Preview_Error() {
    AroundMeScreen_Preview(AroundMeState(error = "An error has occurred"))
}
