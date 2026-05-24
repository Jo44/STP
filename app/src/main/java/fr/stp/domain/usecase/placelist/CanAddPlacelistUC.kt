package fr.stp.domain.usecase.placelist

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Can add placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CanAddPlacelistUC(
    private val placelistRepository: IPlacelistRepository,
    private val quotaLimits: IQuotaLimits,
    private val logger: ILogger
) {
    private val tag = "Can_Add_Placelist_UC"

    /**
     * Can add placelist
     *
     * @return Boolean
     */
    suspend operator fun invoke(): Boolean {
        val currentCount = placelistRepository.countOwnerPlacelists()
        val userLimit = quotaLimits.maxPlacelists()
        val allowed = currentCount < userLimit
        if (allowed) logger.i(tag, "Quota decision : Allowed")
        else logger.i(tag, "Quota decision : Unable to add placelist")
        return allowed
    }
}
