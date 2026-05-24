package fr.stp.data.exception

import fr.stp.domain.exception.FunctionalException

/**
 * Functional exception - Maximum place by placelist count reached
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class MaxPlaceByPlacelistException(override val message: String) : FunctionalException(message)
