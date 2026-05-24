package fr.stp.presentation.feature.splash

/**
 * Splash state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class SplashState {
    /**
     * Initial
     */
    data object Initial : SplashState()

    /**
     * Loading
     */
    data object Loading : SplashState()

    /**
     * Navigate to Around Me
     */
    data object NavigateToAroundMe : SplashState()

    /**
     * Navigate to Offline
     */
    data object NavigateToOffline : SplashState()

    /**
     * Navigate to Log In
     */
    data object NavigateToLogIn : SplashState()
}
