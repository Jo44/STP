package fr.stp.presentation.feature.profile.bugreport

/**
 * Bug report state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class BugReportState {
    /**
     * Initial
     */
    data object Initial : BugReportState()

    /**
     * Loading
     */
    data object Loading : BugReportState()

    /**
     * Success
     *
     * @param message String
     */
    data class Success(val message: String) : BugReportState()

    /**
     * Error
     *
     * @param message String
     */
    data class Error(val message: String) : BugReportState()

    /**
     * Navigate to Profile
     */
    data object NavigateToProfile : BugReportState()

    /**
     * Navigate to Log In
     */
    data object NavigateToLogIn : BugReportState()
}
