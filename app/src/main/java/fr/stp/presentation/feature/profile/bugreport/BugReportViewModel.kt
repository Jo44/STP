package fr.stp.presentation.feature.profile.bugreport

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.service.IFormValidator
import fr.stp.domain.usecase.bugreport.SubmitBugReportUC
import fr.stp.presentation.core.main.MainViewModel
import kotlinx.coroutines.launch

/**
 * Bug report view model
 *
 * @param submitBugReportUC SubmitBugReportUC
 * @param formValidator IFormValidator
 * @param stringProvider IStringProvider
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class BugReportViewModel(
    private val submitBugReportUC: SubmitBugReportUC,
    private val formValidator: IFormValidator,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) : MainViewModel<BugReportState>(BugReportState.Initial) {
    private val tag = "BugReport_ViewModel"

    // Form fields
    var description = mutableStateOf("")

    /**
     * Send bug report
     */
    fun onSendClick() {
        viewModelScope.launch {
            // Loading
            mainUiState.value = BugReportState.Loading
            // Try to send bug report
            try {
                // Check form fields
                formValidator.checkBugReportFields(description.value)
                // Submit bug report
                submitBugReportUC.submit(description.value)
                // Success
                logger.i(tag, "Bug report sent")
                mainUiState.value = BugReportState.Success(stringProvider.bugReportSuccess())
            } catch (ex: Exception) {
                // Error
                logger.e(tag, "Bug report failed", ex)
                mainUiState.value =
                    BugReportState.Error(ex.message ?: stringProvider.technicalError())
            }
        }
    }

    /**
     * Navigate to Profile
     */
    fun onBackClick() {
        mainUiState.value = BugReportState.NavigateToProfile
    }

    /**
     * Navigate to Log In
     */
    override fun onRequireAuthentication() {
        mainUiState.value = BugReportState.NavigateToLogIn
    }

    /**
     * Update description field
     *
     * @param newDescription String
     */
    fun updateDescription(newDescription: String) {
        description.value = newDescription
    }
}
