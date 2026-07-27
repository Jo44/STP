package fr.stp.presentation.feature.auth.login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.stp.data.exception.NotExistUserException
import fr.stp.domain.exception.GoogleSignInCanceledException
import fr.stp.domain.exception.GoogleSignInFailedException
import fr.stp.domain.exception.InvalidEmailException
import fr.stp.domain.exception.InvalidEncodingException
import fr.stp.domain.exception.InvalidPasswordException
import fr.stp.domain.platform.IGoogleAuthGateway
import fr.stp.domain.platform.ILocalizer
import fr.stp.domain.platform.ILogger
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
 * @param localizer ILocalizer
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
    private val localizer: ILocalizer,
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
            } catch (ieex: InvalidEmailException) {
                // Invalid email
                logger.e(tag, "Log-in (classical flow) failed : ${ieex.message}")
                _uiState.value = LogInState.Error(localizer.invalidEmail())
            } catch (ipex: InvalidPasswordException) {
                // Invalid password
                logger.e(tag, "Log-in (classical flow) failed : ${ipex.message}")
                _uiState.value = LogInState.Error(localizer.invalidPassword())
            } catch (iepex: InvalidEncodingException) {
                // Invalid password encoding
                logger.e(tag, "Log-in (classical flow) failed : ${iepex.message}")
                _uiState.value = LogInState.Error(localizer.invalidEncoding())
            } catch (neuex: NotExistUserException) {
                // User does not exist
                logger.e(tag, "Log-in (classical flow) failed : ${neuex.message}")
                _uiState.value = LogInState.Error(localizer.invalidCredentials())
            } catch (ex: Exception) {
                // Unexpected error
                logger.e(tag, "Log-in (classical flow) failed : ${ex.message}")
                _uiState.value = LogInState.Error(localizer.unexpectedError())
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
                            logger.i(tag, "Log-in (Google flow) succeeded")
                            // Navigate to Around Me
                            _uiState.value = LogInState.NavigateToAroundMe()
                        } else {
                            // Empty token
                            throw GoogleSignInFailedException("Empty Google ID token")
                        }
                    } else {
                        // User canceled
                        throw GoogleSignInCanceledException("User canceled")
                    }
                } else {
                    // Google sign-in initialization failed
                    throw GoogleSignInFailedException("Initialization failed")
                }
            } catch (gscex: GoogleSignInCanceledException) {
                // Google login canceled
                logger.e(tag, "Log-in (Google flow) failed : ${gscex.message}")
                _uiState.value = LogInState.Error(localizer.loginGoogleCanceled())
            } catch (gsfex: GoogleSignInFailedException) {
                // Google login failed
                logger.e(tag, "Log-in (Google flow) failed : ${gsfex.message}")
                _uiState.value = LogInState.Error(localizer.loginGoogleFailed())
            } catch (neuex: NotExistUserException) {
                // User does not exist
                logger.e(tag, "Log-in (Google flow) failed : ${neuex.message}")
                _uiState.value = LogInState.Error(localizer.invalidCredentials())
            } catch (ex: Exception) {
                // Unexpected error
                logger.e(tag, "Log-in (Google flow) failed : ${ex.message}")
                _uiState.value = LogInState.Error(localizer.unexpectedError())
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
