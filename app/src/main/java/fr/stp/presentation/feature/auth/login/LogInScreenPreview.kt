package fr.stp.presentation.feature.auth.login

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.preview.ScreenPreviews

import fr.stp.presentation.style.AppTheme

/**
 * Log In screen preview
 *
 * @param uiState LogInState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun LogInScreen_Preview(uiState: LogInState = LogInState.Initial) {
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Render screen
    AppTheme {
        BackgroundImage(
            isBlur = true,
            content = {
                LogInView(
                    isLandscape = isLandscape,
                    uiState = uiState,
                    email = "",
                    password = "",
                    onEmailChange = { },
                    onPasswordChange = { },
                    onLogInClassicalClick = { _: String, _: String -> },
                    onLogInGoogleClick = { },
                    onSignUpClick = { }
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
fun LogInScreen_Preview_Initial() {
    LogInScreen_Preview(LogInState.Initial)
}

@ScreenPreviews
@Composable
fun LogInScreen_Preview_Loading() {
    LogInScreen_Preview(LogInState.Loading)
}

@ScreenPreviews
@Composable
fun LogInScreen_Preview_Error() {
    LogInScreen_Preview(LogInState.Error("Google sign-in failed"))
}
