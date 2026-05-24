package fr.stp.domain.usecase.place

import fr.stp.domain.model.resource.Place
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlaceRepository

/**
 * Get place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GetPlaceUC(
    private val placeRepository: IPlaceRepository,
    private val logger: ILogger
) {
    private val tag = "Get_Place_UC"

    /**
     * Get place
     *
     * @param placeId Int
     * @return Place?
     */
    suspend operator fun invoke(placeId: Int): Place? {
        logger.i(tag, "Retrieving place [$placeId]")
        return try {
            placeRepository.getPlace(placeId)
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving place [$placeId]", ex)
            null
        }
    }
}
