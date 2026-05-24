package fr.stp.domain.service

import fr.stp.domain.exception.InvalidDescriptionException
import fr.stp.domain.exception.InvalidEmailException
import fr.stp.domain.exception.InvalidNameException

/**
 * Form validator interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IFormValidator {
    /**
     * Validate log-in form fields
     *
     * @param email String
     * @param password String
     * @throws InvalidEmailException | InvalidPasswordException
     * @return Unit
     */
    fun checkLogInFields(email: String, password: String)

    /**
     * Validate sign-up form fields
     *
     * @param name String
     * @param email String
     * @param password String
     * @param confirmPassword String
     * @throws InvalidNameException | InvalidEmailException | InvalidPasswordException |
     * InvalidEncodingException | MismatchPasswordException
     * @return Unit
     */
    fun checkSignUpFields(name: String, email: String, password: String, confirmPassword: String)

    /**
     * Validate bug report form fields
     *
     * @param description String
     * @throws InvalidDescriptionException
     * @return Unit
     */
    fun checkBugReportFields(description: String)
}
