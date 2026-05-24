package fr.stp.domain.exception

/**
 * Functional exception - Invalid description
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class InvalidDescriptionException(override val message: String) : FunctionalException(message)
