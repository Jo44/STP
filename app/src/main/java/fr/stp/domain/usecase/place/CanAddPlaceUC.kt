package fr.stp.domain.usecase.place

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.repository.IPlaceRepository

/**
 * Can add place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CanAddPlaceUC(
    private val placeRepository: IPlaceRepository,
    private val quotaLimits: IQuotaLimits,
    private val logger: ILogger
) {
    private val tag = "Can_Add_Place_UC"

    /**
     * Can add place
     *
     * @return Boolean
     */
    suspend operator fun invoke(): Boolean {
        val currentCount = placeRepository.countOwnerPlaces()
        val userLimit = quotaLimits.maxPlaces()
        val allowed = currentCount < userLimit
        if (allowed) logger.i(tag, "Quota decision : Allowed")
        else logger.i(tag, "Quota decision : Unable to add place")
        return allowed
    }
}
