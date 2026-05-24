package fr.stp.domain.usecase.placelist

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Can add place to placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CanAddPlaceToPlacelistUC(
    private val placelistRepository: IPlacelistRepository,
    private val quotaLimits: IQuotaLimits,
    private val logger: ILogger
) {
    private val tag = "Can_Add_Place_To_Placelist_UC"

    /**
     * Can add place to placelist
     *
     * @param placelistId Int
     * @return Boolean
     */
    suspend operator fun invoke(placelistId: Int): Boolean {
        val currentCount = placelistRepository.countPlacesInPlacelist(placelistId)
        val userLimit = quotaLimits.maxPlacesByPlacelist()
        val allowed = currentCount < userLimit
        if (allowed) logger.i(tag, "Quota decision : Allowed")
        else logger.i(tag, "Quota decision : Unable to add place to placelist")
        return allowed
    }
}
