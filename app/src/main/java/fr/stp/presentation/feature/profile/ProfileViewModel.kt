package fr.stp.presentation.feature.profile

import androidx.lifecycle.viewModelScope
import fr.stp.domain.model.auth.ProfileInfo
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.usecase.auth.GetProfileInfoUC
import fr.stp.domain.usecase.auth.LogOutUC
import fr.stp.presentation.core.main.MainViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Profile view model
 *
 * @param getProfileInfoUC GetProfileInfoUC
 * @param logOutUC LogOutUC
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class ProfileViewModel(
    private val getProfileInfoUC: GetProfileInfoUC,
    private val logOutUC: LogOutUC,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) : MainViewModel<ProfileState>(ProfileState.Initial) {
    private val tag = "Profile_ViewModel"

    // Profile information
    private val _profileInfo = MutableStateFlow<ProfileInfo?>(null)
    val profileInfo: StateFlow<ProfileInfo?> = _profileInfo.asStateFlow()

    /**
     * Initialize
     */
    init {
        // Load profile information
        loadProfileInfo()
    }

    /**
     * Load profile information
     */
    private fun loadProfileInfo() {
        viewModelScope.launch { _profileInfo.value = getProfileInfoUC() }
    }

    /**
     * Log out
     */
    fun onLogOutClick() {
        logger.i(tag, "Log out requested")
        viewModelScope.launch {
            // Log out
            logOutUC()
            // Navigate to Log In
            mainUiState.value = ProfileState.NavigateToLogIn
        }
    }

    /**
     * Navigate to Bug Report
     */
    fun onBugReportClick() {
        mainUiState.value = ProfileState.NavigateToBugReport
    }

    /**
     * Navigate to Log In
     */
    override fun onRequireAuthentication() {
        mainUiState.value = ProfileState.NavigateToLogIn
    }

    /**
     * Handle bug report success
     */
    fun onReportSuccess() {
        mainUiState.value = ProfileState.Success(stringProvider.bugReportSuccess())
    }
}
