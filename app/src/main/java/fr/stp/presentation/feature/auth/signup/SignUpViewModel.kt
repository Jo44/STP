package fr.stp.presentation.feature.auth.signup

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.stp.data.exception.NotExistUserException
import fr.stp.domain.exception.InvalidEmailException
import fr.stp.domain.exception.InvalidEncodingException
import fr.stp.domain.exception.InvalidNameException
import fr.stp.domain.exception.InvalidPasswordException
import fr.stp.domain.exception.MismatchPasswordException
import fr.stp.domain.platform.ILocalizer
import fr.stp.domain.platform.ILogger
import fr.stp.domain.service.IFormValidator
import fr.stp.domain.usecase.auth.SignUpUC
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Sign Up view model
 *
 * @param signUpUC SignUpUC
 * @param formValidator IFormValidator
 * @param localizer ILocalizer
 * @param logger ILogger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class SignUpViewModel(
    private val signUpUC: SignUpUC,
    private val formValidator: IFormValidator,
    private val localizer: ILocalizer,
    private val logger: ILogger
) : ViewModel() {
    private val tag = "Sign_Up_ViewModel"

    // UI state
    private val _uiState = MutableStateFlow<SignUpState>(SignUpState.Initial)
    val uiState: StateFlow<SignUpState> = _uiState.asStateFlow()

    // Form fields
    var name = mutableStateOf("")
    var email = mutableStateOf("")
    var password = mutableStateOf("")
    var confirmPassword = mutableStateOf("")

    /**
     * Sign-up
     *
     * @param name String
     * @param email String
     * @param password String
     * @param confirmPassword String
     */
    fun onSignUpClick(name: String, email: String, password: String, confirmPassword: String) {
        viewModelScope.launch {
            // Loading
            _uiState.value = SignUpState.Loading
            try {
                // Check form fields
                formValidator.checkSignUpFields(name, email, password, confirmPassword)
                // Sign-up user
                signUpUC(name, email, password)
                // Success
                logger.i(tag, "Sign-up succeeded")
                // Navigate to Around Me
                _uiState.value = SignUpState.NavigateToAroundMe()
            } catch (inex: InvalidNameException) {
                // Invalid name
                logger.e(tag, "Sign-up failed : ${inex.message}")
                _uiState.value = SignUpState.Error(localizer.invalidName())
            } catch (ieex: InvalidEmailException) {
                // Invalid email
                logger.e(tag, "Sign-up failed : ${ieex.message}")
                _uiState.value = SignUpState.Error(localizer.invalidEmail())
            } catch (ipex: InvalidPasswordException) {
                // Invalid password
                logger.e(tag, "Sign-up failed : ${ipex.message}")
                _uiState.value = SignUpState.Error(localizer.invalidPassword())
            } catch (iepex: InvalidEncodingException) {
                // Invalid password encoding
                logger.e(tag, "Sign-up failed : ${iepex.message}")
                _uiState.value = SignUpState.Error(localizer.invalidEncoding())
            } catch (mpex: MismatchPasswordException) {
                // Mismatch password
                logger.e(tag, "Sign-up failed : ${mpex.message}")
                _uiState.value = SignUpState.Error(localizer.mismatchPassword())
            } catch (neex: NotExistUserException) {
                // Not exist user
                logger.e(tag, "Sign-up failed : ${neex.message}")
                _uiState.value = SignUpState.Error(localizer.notExistUser())
            } catch (ex: Exception) {
                // Unexpected error
                logger.e(tag, "Sign-up failed : ${ex.message}")
                _uiState.value = SignUpState.Error(localizer.technicalError())
            }
        }
    }

    /**
     * Navigate to Log In
     */
    fun onLogInClick() {
        _uiState.value = SignUpState.NavigateToLogIn
    }

    /**
     * Update name field
     *
     * @param newName String
     */
    fun updateName(newName: String) {
        name.value = newName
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
     * Update confirm password field
     *
     * @param newConfirmPassword String
     */
    fun updateConfirmPassword(newConfirmPassword: String) {
        confirmPassword.value = newConfirmPassword
    }

    /**
     * Reset state
     */
    fun resetState() {
        _uiState.value = SignUpState.Initial
    }
}
