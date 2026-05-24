package fr.stp.domain.usecase.place

import fr.stp.domain.model.resource.Place
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlaceRepository

/**
 * Delete place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class DeletePlaceUC(
    private val placeRepository: IPlaceRepository,
    private val logger: ILogger
) {
    private val tag = "Delete_Place_UC"

    /**
     * Delete place
     *
     * @param placeId Int
     * @return Place?
     */
    suspend operator fun invoke(placeId: Int): Place? {
        logger.i(tag, "Deleting place [$placeId]")
        return try {
            placeRepository.deletePlace(placeId)
        } catch (ex: Exception) {
            logger.e(tag, "Error while deleting place [$placeId]", ex)
            null
        }
    }
}
