package fr.stp.presentation.feature.auth.login

/**
 * Log In state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class LogInState {
    /**
     * Initial
     */
    data object Initial : LogInState()

    /**
     * Loading
     */
    data object Loading : LogInState()

    /**
     * Error
     *
     * @param message String
     */
    data class Error(val message: String) : LogInState()

    /**
     * Navigate to Around Me
     *
     * @param showWelcome Boolean
     */
    data class NavigateToAroundMe(val showWelcome: Boolean = false) : LogInState()

    /**
     * Navigate to Sign Up
     */
    data object NavigateToSignUp : LogInState()
}
