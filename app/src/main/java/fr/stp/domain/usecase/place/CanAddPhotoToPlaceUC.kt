package fr.stp.domain.usecase.place

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.repository.IPlaceRepository

/**
 * Can add photo to place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CanAddPhotoToPlaceUC(
    private val placeRepository: IPlaceRepository,
    private val quotaLimits: IQuotaLimits,
    private val logger: ILogger
) {
    private val tag = "Can_Add_Photo_To_Place_UC"

    /**
     * Can add photo to place
     *
     * @param placeId Int
     * @return Boolean
     */
    suspend operator fun invoke(placeId: Int): Boolean {
        val currentCount = placeRepository.countPhotos(placeId)
        val userLimit = quotaLimits.maxPhotosByPlace()
        val allowed = currentCount < userLimit
        if (allowed) logger.i(tag, "Quota decision : Allowed")
        else logger.i(tag, "Quota decision : Unable to add photo")
        return allowed
    }
}
