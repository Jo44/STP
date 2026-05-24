package fr.stp.presentation.feature.offline

import android.os.Process
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.usecase.auth.CheckAPIStateUC
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Offline view model
 *
 * @param checkAPIStateUC CheckAPIStateUC
 * @param stringProvider IStringProvider
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class OfflineViewModel(
    private val checkAPIStateUC: CheckAPIStateUC,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) : ViewModel() {
    private val tag = "Offline_ViewModel"

    // UI state
    private val _uiState = MutableStateFlow<OfflineState>(OfflineState.Initial)
    val uiState: StateFlow<OfflineState> = _uiState.asStateFlow()

    /**
     * Check API state
     */
    fun onRetryClick() {
        viewModelScope.launch {
            // Loading
            _uiState.value = OfflineState.Loading
            // Check API state
            if (checkAPIStateUC()) {
                logger.i(tag, "API is available")
                // Navigate to Splash
                _uiState.value = OfflineState.NavigateToSplash
            } else {
                // Error
                val errorMessage = stringProvider.offlineError()
                logger.i(tag, errorMessage)
                _uiState.value = OfflineState.Error(errorMessage)
            }
        }
    }

    /**
     * Close app
     */
    fun onCloseClick() {
        // Kill process
        Process.killProcess(Process.myPid())
    }

    /**
     * Reset state
     */
    fun resetState() {
        _uiState.value = OfflineState.Initial
    }
}
