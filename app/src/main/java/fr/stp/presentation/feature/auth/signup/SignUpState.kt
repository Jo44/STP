package fr.stp.presentation.feature.auth.signup

/**
 * Sign Up state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class SignUpState {
    /**
     * Initial
     */
    data object Initial : SignUpState()

    /**
     * Loading
     */
    data object Loading : SignUpState()

    /**
     * Error
     *
     * @param message String
     */
    data class Error(val message: String) : SignUpState()

    /**
     * Navigate to Around Me
     *
     * @param showWelcome Boolean
     */
    data class NavigateToAroundMe(val showWelcome: Boolean = true) : SignUpState()

    /**
     * Navigate to Log In
     */
    data object NavigateToLogIn : SignUpState()
}
