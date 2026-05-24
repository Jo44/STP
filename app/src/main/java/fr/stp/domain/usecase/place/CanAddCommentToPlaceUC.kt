package fr.stp.domain.usecase.place

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.repository.IPlaceRepository

/**
 * Can add comment to place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CanAddCommentToPlaceUC(
    private val placeRepository: IPlaceRepository,
    private val quotaLimits: IQuotaLimits,
    private val logger: ILogger
) {
    private val tag = "Can_Add_Comment_To_Place_UC"

    /**
     * Can add comment to place
     *
     * @param placeId Int
     * @return Boolean
     */
    suspend operator fun invoke(placeId: Int): Boolean {
        val currentCount = placeRepository.countOwnerComment(placeId)
        val userLimit = quotaLimits.maxCommentsByPlace()
        val allowed = currentCount < userLimit
        if (allowed) logger.i(tag, "Quota decision : Allowed")
        else logger.i(tag, "Quota decision : Unable to add comment")
        return allowed
    }
}
