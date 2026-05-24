package fr.stp.presentation.feature.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.stp.domain.platform.ILogger
import fr.stp.domain.usecase.auth.CheckAPIStateUC
import fr.stp.domain.usecase.auth.CheckUserAuthUC
import fr.stp.domain.usecase.geoloc.CheckGeoLocPermissionUC
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Splash view model
 *
 * @param checkGeoLocPermissionUC CheckGeoLocPermissionUC
 * @param checkAPIStateUC CheckAPIStateUC
 * @param checkUserAuthUC CheckUserAuthUC
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class SplashViewModel(
    private val checkGeoLocPermissionUC: CheckGeoLocPermissionUC,
    private val checkAPIStateUC: CheckAPIStateUC,
    private val checkUserAuthUC: CheckUserAuthUC,
    private val logger: ILogger
) : ViewModel() {
    private val tag = "Splash_ViewModel"

    // UI state
    private val _uiState = MutableStateFlow<SplashState>(SplashState.Initial)
    val uiState: StateFlow<SplashState> = _uiState.asStateFlow()

    // Splash screen duration (ms)
    private val minDuration = 2500L
    private var startTime = 0L

    /**
     * Initialize
     */
    init {
        viewModelScope.launch {
            // Loading
            _uiState.value = SplashState.Loading
            // Set start time
            startTime = System.currentTimeMillis()
            // Check if geolocation permission is granted
            checkGeoLocPermissionUC()
            // Check if API is available
            if (checkAPIStateUC()) {
                logger.i(tag, "API is available")
                // Check if user is authenticated
                if (checkUserAuthUC()) {
                    logger.i(tag, "User authenticated")
                    // Ensure screen minimum duration
                    ensureMinimumDuration()
                    // Navigate to Around Me
                    _uiState.value = SplashState.NavigateToAroundMe
                } else {
                    logger.i(tag, "User must log in")
                    // Ensure screen minimum duration
                    ensureMinimumDuration()
                    // Navigate to Log In
                    _uiState.value = SplashState.NavigateToLogIn
                }
            } else {
                logger.i(tag, "API is not available")
                // Ensure screen minimum duration
                ensureMinimumDuration()
                // Navigate to Offline
                _uiState.value = SplashState.NavigateToOffline
            }
        }
    }

    /**
     * Ensure minimum duration
     */
    private suspend fun ensureMinimumDuration() {
        val elapsedTime = System.currentTimeMillis() - startTime
        if (elapsedTime < minDuration) {
            delay(minDuration - elapsedTime)
        }
    }

    /**
     * Reset state
     */
    fun resetState() {
        _uiState.value = SplashState.Initial
    }
}
