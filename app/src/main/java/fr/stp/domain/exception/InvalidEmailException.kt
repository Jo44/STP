package fr.stp.domain.exception

/**
 * Functional exception - Invalid email
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class InvalidEmailException(override val message: String) : FunctionalException(message)
