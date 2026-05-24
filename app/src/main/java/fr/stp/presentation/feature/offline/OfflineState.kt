package fr.stp.presentation.feature.offline

/**
 * Offline state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class OfflineState {
    /**
     * Initial
     */
    data object Initial : OfflineState()

    /**
     * Loading
     */
    data object Loading : OfflineState()

    /**
     * Error
     *
     * @param message String
     */
    data class Error(val message: String) : OfflineState()

    /**
     * Navigate to Splash
     */
    data object NavigateToSplash : OfflineState()
}
