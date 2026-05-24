package fr.stp.domain.exception

/**
 * Technical exception - Unknown exception
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class UnknownException(override val message: String) : TechnicalException(message)
