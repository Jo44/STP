package fr.stp.domain.usecase.placelist

import fr.stp.domain.model.resource.Placelist
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Delete placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class DeletePlacelistUC(
    private val placelistRepository: IPlacelistRepository,
    private val logger: ILogger
) {
    private val tag = "Delete_Placelist_UC"

    /**
     * Delete placelist
     *
     * @param placelistId Int
     * @return Placelist?
     */
    suspend operator fun invoke(placelistId: Int): Placelist? {
        logger.i(tag, "Deleting placelist [$placelistId]")
        return try {
            placelistRepository.deletePlacelist(placelistId)
        } catch (ex: Exception) {
            logger.e(tag, "Error while deleting placelist [$placelistId]", ex)
            null
        }
    }
}
