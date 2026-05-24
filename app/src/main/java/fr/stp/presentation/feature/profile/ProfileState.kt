package fr.stp.presentation.feature.profile

/**
 * Profile state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class ProfileState {
    /**
     * Initial
     */
    data object Initial : ProfileState()

    /**
     * Loading
     */
    data object Loading : ProfileState()

    /**
     * Success
     *
     * @param message String
     */
    data class Success(val message: String) : ProfileState()

    /**
     * Error
     *
     * @param message String
     */
    data class Error(val message: String) : ProfileState()

    /**
     * Navigate to Bug Report
     */
    data object NavigateToBugReport : ProfileState()

    /**
     * Navigate to Log In
     */
    data object NavigateToLogIn : ProfileState()
}
