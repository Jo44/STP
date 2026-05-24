package fr.stp.presentation.feature.auth.signup

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.preview.ScreenPreviews

import fr.stp.presentation.style.AppTheme

/**
 * Sign Up screen preview
 *
 * @param uiState SignUpState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun SignUpScreen_Preview(uiState: SignUpState = SignUpState.Initial) {
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Render screen
    AppTheme {
        BackgroundImage(
            isBlur = true,
            content = {
                SignUpView(
                    isLandscape = isLandscape,
                    uiState = uiState,
                    name = "",
                    email = "",
                    password = "",
                    confirmPassword = "",
                    onNameChange = { },
                    onEmailChange = { },
                    onPasswordChange = { },
                    onConfirmPasswordChange = { },
                    onSignUpClick = { _: String, _: String, _: String, _: String -> },
                    onLogInClick = { }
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
fun SignUpScreen_Preview_Initial() {
    SignUpScreen_Preview(SignUpState.Initial)
}

@ScreenPreviews
@Composable
fun SignUpScreen_Preview_Loading() {
    SignUpScreen_Preview(SignUpState.Loading)
}

@ScreenPreviews
@Composable
fun SignUpScreen_Preview_Error() {
    SignUpScreen_Preview(SignUpState.Error("Passwords do not match"))
}
