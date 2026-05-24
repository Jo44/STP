package fr.stp.domain.exception

/**
 * Functional exception - Invalid password
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class InvalidPasswordException(override val message: String) : FunctionalException(message)
