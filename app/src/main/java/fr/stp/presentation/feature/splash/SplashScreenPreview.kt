package fr.stp.presentation.feature.splash

import androidx.compose.runtime.Composable
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.preview.ScreenPreviews
import fr.stp.presentation.style.AppTheme

/**
 * Splash screen preview
 *
 * @param uiState SplashState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun SplashScreen_Preview(uiState: SplashState = SplashState.Initial) {
    // Render screen
    AppTheme {
        BackgroundImage(
            isBlur = false,
            content = {
                SplashView(
                    uiState = uiState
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
fun SplashScreen_Preview_Initial() {
    SplashScreen_Preview(SplashState.Initial)
}

@ScreenPreviews
@Composable
fun SplashScreen_Preview_Loading() {
    SplashScreen_Preview(SplashState.Loading)
}
