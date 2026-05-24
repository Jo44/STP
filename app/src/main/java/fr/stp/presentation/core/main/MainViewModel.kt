package fr.stp.presentation.core.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.stp.presentation.feature.auth.AuthState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Main view model
 *
 * @param S state type
 * @param initialState S
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
abstract class MainViewModel<S>(
    private val initialState: S
) : ViewModel() {

    // UI state
    protected val mainUiState = MutableStateFlow<S>(initialState)
    val uiState: StateFlow<S> = mainUiState.asStateFlow()

    /**
     * Initialize
     */
    init {
        // Observe authentication state
        observeAuthState()
    }

    /**
     * Observe authentication state
     */
    private fun observeAuthState() {
        viewModelScope.launch {
            AuthState.needAuthentication.collect { needReAuth ->
                if (needReAuth) {
                    // Signal re-authentication requirement
                    onRequireAuthentication()
                    // Reset authentication state
                    AuthState.reset()
                }
            }
        }
    }

    /**
     * Authentication is required
     */
    protected abstract fun onRequireAuthentication()

    /**
     * Reset state
     */
    fun resetState() {
        mainUiState.value = initialState
    }
}
