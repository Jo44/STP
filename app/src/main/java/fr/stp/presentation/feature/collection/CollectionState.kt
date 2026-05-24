package fr.stp.presentation.feature.collection

/**
 * Collection state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class CollectionState {
    /**
     * Initial
     */
    data object Initial : CollectionState()

    /**
     * Loading
     */
    data object Loading : CollectionState()

    /**
     * Success
     *
     * @param message String
     */
    data class Success(val message: String) : CollectionState()

    /**
     * Error
     *
     * @param message String
     */
    data class Error(val message: String) : CollectionState()

    /**
     * Navigate to Log In
     */
    data object NavigateToLogIn : CollectionState()
}
