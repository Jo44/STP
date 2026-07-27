package fr.stp.domain.service

import fr.stp.domain.exception.InvalidDescriptionException
import fr.stp.domain.exception.InvalidEmailException
import fr.stp.domain.exception.InvalidEncodingException
import fr.stp.domain.exception.InvalidNameException
import fr.stp.domain.exception.InvalidPasswordException
import fr.stp.domain.exception.MismatchPasswordException

/**
 * Form validator implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class FormValidator : IFormValidator {
    /**
     * Validate log-in form fields
     *
     * @param email String
     * @param password String
     * @throws InvalidEmailException | InvalidPasswordException
     * @return Unit
     */
    override fun checkLogInFields(email: String, password: String) {
        // Validate email field
        if (!isValidEmail(email)) {
            throw InvalidEmailException("Invalid email")
        }
        // Validate password field
        if (!isValidPassword(password)) {
            throw InvalidPasswordException("Invalid password")
        }
        // Ensure password can be encoded
        if (GlobalTools.encode(password).isNullOrEmpty()) {
            throw InvalidEncodingException("Invalid password encoding")
        }
    }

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
    override fun checkSignUpFields(
        name: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {
        // Validate name field
        if (!isValidName(name)) {
            throw InvalidNameException("Invalid name")
        }
        // Validate email field
        if (!isValidEmail(email)) {
            throw InvalidEmailException("Invalid email")
        }
        // Validate password field
        if (!isValidPassword(password)) {
            throw InvalidPasswordException("Invalid password")
        }
        // Ensure password can be encoded
        if (GlobalTools.encode(password).isNullOrEmpty()) {
            throw InvalidEncodingException("Invalid password encoding")
        }
        // Ensure both password fields match
        if (password != confirmPassword) {
            throw MismatchPasswordException("Passwords do not match")
        }
    }

    /**
     * Validate bug report form fields
     *
     * @param description String
     * @throws InvalidDescriptionException
     * @return Unit
     */
    override fun checkBugReportFields(description: String) {
        // Validate description field
        if (!isValidBugDescription(description)) {
            throw InvalidDescriptionException("Bug description must contain between 10 and 500 characters")
        }
    }

    /**
     * Check whether name match expected pattern
     *
     * @param name String
     * @return Boolean
     */
    private fun isValidName(name: String): Boolean {
        // Must contain between 3 and 30 alphanumeric characters (spaces allowed)
        return name.matches(Regex("^[a-zA-Z0-9 ]{3,30}$"))
    }

    /**
     * Check whether email match expected pattern
     *
     * @param email String
     * @return Boolean
     */
    private fun isValidEmail(email: String): Boolean {
        // Must contain between 6 and 100 characters
        // Match valid email pattern (username@domain.tld)
        return email.length in 6..100 && email.matches(Regex("^(?!@)[a-zA-Z0-9._%+-]{1,64}@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"))
    }

    /**
     * Check whether password match expected pattern
     *
     * @param password String
     * @return Boolean
     */
    private fun isValidPassword(password: String): Boolean {
        // Must contain between 8 and 30 characters
        // Must contain at least one uppercase letter, one lowercase letter, one digit and one symbol
        // Allowed symbols : (@\$!%*?&+-)
        return password.matches(Regex("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&+-])[A-Za-z\\d@$!%*?&+-]{8,30}$"))
    }

    /**
     * Check whether bug description match expected pattern
     *
     * @param description String
     * @return Boolean
     */
    private fun isValidBugDescription(description: String): Boolean {
        // Must contain between 10 and 500 characters
        return description.length in 10..500
    }
}
