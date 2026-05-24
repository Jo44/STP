package fr.stp.presentation.feature.collection

import fr.stp.domain.platform.ILogger
import fr.stp.presentation.core.main.MainViewModel

/**
 * Collection view model
 *
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CollectionViewModel(
    private val logger: ILogger
) : MainViewModel<CollectionState>(CollectionState.Initial) {
    private val tag = "Collection_ViewModel"

    /**
     * Navigate to Log In
     */
    override fun onRequireAuthentication() {
        mainUiState.value = CollectionState.NavigateToLogIn
    }
}
