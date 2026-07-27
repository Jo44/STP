package fr.stp.presentation.feature.aroundme

import androidx.lifecycle.viewModelScope
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.ILocalizer
import fr.stp.domain.usecase.auth.GetProfileInfoUC
import fr.stp.presentation.core.main.MainViewModel
import kotlinx.coroutines.launch

/**
 * Around Me view model
 *
 * @param getProfileInfoUC GetProfileInfoUC
 * @param stringProvider IStringProvider
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AroundMeViewModel(
    private val getProfileInfoUC: GetProfileInfoUC,
    private val stringProvider: ILocalizer,
    private val logger: ILogger
) : MainViewModel<AroundMeState>(AroundMeState()) {
    private val tag = "Around_Me_ViewModel"

    // TODO

    /**
     * Navigate to Log In
     */
    override fun onRequireAuthentication() {
        mainUiState.value = mainUiState.value.copy(navigateToLogIn = true)
    }

    /**
     * Handle authentication success
     */
    fun onAuthSuccess() {
        viewModelScope.launch {
            val profile = getProfileInfoUC()
            mainUiState.value = mainUiState.value.copy(
                message = stringProvider.connected(profile.name)
            )
        }
    }
}
