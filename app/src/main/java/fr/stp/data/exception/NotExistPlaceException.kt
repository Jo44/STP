package fr.stp.data.exception

import fr.stp.domain.exception.FunctionalException

/**
 * Functional exception - Place does not exist
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class NotExistPlaceException(override val message: String) : FunctionalException(message)
