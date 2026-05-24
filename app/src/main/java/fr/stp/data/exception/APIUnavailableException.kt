package fr.stp.data.exception

import fr.stp.domain.exception.TechnicalException

/**
 * Technical exception - API unavailable
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class APIUnavailableException(message: String) : TechnicalException(message)
