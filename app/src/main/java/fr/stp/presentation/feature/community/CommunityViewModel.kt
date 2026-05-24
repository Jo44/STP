package fr.stp.presentation.feature.community

import fr.stp.domain.platform.ILogger
import fr.stp.presentation.core.main.MainViewModel

/**
 * Community view model
 *
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CommunityViewModel(
    private val logger: ILogger
) : MainViewModel<CommunityState>(CommunityState.Initial) {
    private val tag = "Community_ViewModel"

    /**
     * Navigate to Log In
     */
    override fun onRequireAuthentication() {
        mainUiState.value = CommunityState.NavigateToLogIn
    }
}
