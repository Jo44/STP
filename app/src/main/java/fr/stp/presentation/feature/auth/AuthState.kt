package fr.stp.presentation.feature.auth

import fr.stp.domain.state.IAuthState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Authentication state implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
object AuthState : IAuthState {

    // Authentication requirement
    private val _needAuthentication = MutableStateFlow(false)
    val needAuthentication: StateFlow<Boolean> = _needAuthentication.asStateFlow()

    /**
     * Authentication required
     */
    override fun require() {
        _needAuthentication.value = true
    }

    /**
     * Reset authentication state
     */
    fun reset() {
        _needAuthentication.value = false
    }
}
