package fr.stp.domain.usecase.placelist

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Can add comment to placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CanAddCommentToPlacelistUC(
    private val placelistRepository: IPlacelistRepository,
    private val quotaLimits: IQuotaLimits,
    private val logger: ILogger
) {
    private val tag = "Can_Add_Comment_To_Placelist_UC"

    /**
     * Can add comment to placelist
     *
     * @param placelistId Int
     * @return Boolean
     */
    suspend operator fun invoke(placelistId: Int): Boolean {
        val currentCount = placelistRepository.countOwnerComment(placelistId)
        val userLimit = quotaLimits.maxCommentsByPlacelist()
        val allowed = currentCount < userLimit
        if (allowed) logger.i(tag, "Quota decision : Allowed")
        else logger.i(tag, "Quota decision : Unable to add comment")
        return allowed
    }
}
