package fr.stp.domain.exception

/**
 * Functional exception - Invalid encoding
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class InvalidEncodingException(override val message: String) : FunctionalException(message)
