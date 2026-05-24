package fr.stp.presentation.feature.auth.login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.stp.domain.platform.IGoogleAuthGateway
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.service.IFormValidator
import fr.stp.domain.usecase.auth.ClassicalLogInUC
import fr.stp.domain.usecase.auth.GoogleLogInUC

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Log In view model
 *
 * @param classicalLogInUC ClassicalLogInUC
 * @param googleLogInUC GoogleLogInUC
 * @param formValidator IFormValidator
 * @param googleAuthGateway IGoogleAuthGateway
 * @param stringProvider IStringProvider
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class LogInViewModel(
    private val classicalLogInUC: ClassicalLogInUC,
    private val googleLogInUC: GoogleLogInUC,
    private val formValidator: IFormValidator,
    private val googleAuthGateway: IGoogleAuthGateway,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) : ViewModel() {
    private val tag = "Log_In_ViewModel"

    // UI state
    private val _uiState = MutableStateFlow<LogInState>(LogInState.Initial)
    val uiState: StateFlow<LogInState> = _uiState.asStateFlow()

    // Form fields
    var email = mutableStateOf("")
    var password = mutableStateOf("")

    /**
     * Log-in (classical flow)
     *
     * @param email String
     * @param password String
     */
    fun onLogInClassicalClick(email: String, password: String) {
        viewModelScope.launch {
            // Loading
            _uiState.value = LogInState.Loading
            try {
                // Check form fields
                formValidator.checkLogInFields(email, password)
                // Log-in user (classical flow)
                classicalLogInUC(email, password)
                // Success
                logger.i(tag, "Log-in (classical flow) succeeded")
                // Navigate to Around Me
                _uiState.value = LogInState.NavigateToAroundMe()
            } catch (ex: Exception) {
                // Error
                logger.e(tag, "Log-in (classical flow) failed", ex)
                _uiState.value = LogInState.Error(ex.message ?: stringProvider.technicalError())
            }
        }
    }

    /**
     * Log-in (Google flow)
     */
    fun onLogInGoogleClick() {
        viewModelScope.launch {
            // Loading
            _uiState.value = LogInState.Loading
            try {
                // Initialize Google sign-in
                if (googleAuthGateway.startSignIn()) {
                    // Retrieve Google ID token
                    val googleIdToken = googleAuthGateway.getIdToken()
                    // Check if user canceled authentication
                    if (!googleAuthGateway.wasUserCanceled()) {
                        // Check if Google ID token is valid
                        if (!googleIdToken.isNullOrEmpty()) {
                            // Log-in user (Google flow)
                            googleLogInUC(googleIdToken)
                            // Success
                            logger.i(tag, "Sign-in (Google flow) succeeded")
                            // Navigate to Around Me
                            _uiState.value = LogInState.NavigateToAroundMe()
                        } else {
                            // Empty token
                            logger.e(tag, "Google ID token is empty")
                            _uiState.value = LogInState.Error(stringProvider.loginGoogleFailed())
                        }
                    } else {
                        // User canceled authentication
                        logger.e(tag, "Sign-in (Google flow) canceled")
                        _uiState.value = LogInState.Error(stringProvider.loginGoogleCanceled())
                    }
                } else {
                    // Failed
                    val reason = googleAuthGateway.getLastFailureReason()
                    val errorMessage = when (reason) {
                        "NO_CREDENTIAL" -> stringProvider.loginGoogleNotAvailable()
                        "NO_ACTIVITY" -> stringProvider.loginGoogleFailed()
                        else -> stringProvider.loginGoogleFailed()
                    }
                    logger.e(tag, "Google sign-in initialization failed (reason=$reason)")
                    _uiState.value = LogInState.Error(errorMessage)
                }
            } catch (ex: Exception) {
                // Error
                logger.e(tag, "Sign-in (Google flow) failed", ex)
                _uiState.value = LogInState.Error(stringProvider.loginGoogleFailed())
            }
        }
    }

    /**
     * Navigate to Sign Up
     */
    fun onSignUpClick() {
        _uiState.value = LogInState.NavigateToSignUp
    }

    /**
     * Update email field
     *
     * @param newEmail String
     */
    fun updateEmail(newEmail: String) {
        email.value = newEmail
    }

    /**
     * Update password field
     *
     * @param newPassword String
     */
    fun updatePassword(newPassword: String) {
        password.value = newPassword
    }

    /**
     * Reset state
     */
    fun resetState() {
        _uiState.value = LogInState.Initial
    }
}
