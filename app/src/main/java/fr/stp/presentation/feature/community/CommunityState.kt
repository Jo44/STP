package fr.stp.presentation.feature.community

/**
 * Community state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class CommunityState {
    /**
     * Initial
     */
    data object Initial : CommunityState()

    /**
     * Loading
     */
    data object Loading : CommunityState()

    /**
     * Success
     *
     * @param message String
     */
    data class Success(val message: String) : CommunityState()

    /**
     * Error
     *
     * @param message String
     */
    data class Error(val message: String) : CommunityState()

    /**
     * Navigate to Log In
     */
    data object NavigateToLogIn : CommunityState()
}
