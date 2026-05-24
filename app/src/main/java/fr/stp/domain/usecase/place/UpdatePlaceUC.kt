package fr.stp.domain.usecase.place

import fr.stp.domain.model.resource.Place
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlaceRepository

/**
 * Update place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class UpdatePlaceUC(
    private val placeRepository: IPlaceRepository,
    private val logger: ILogger
) {
    private val tag = "Update_Place_UC"

    /**
     * Update place
     *
     * @param place Place
     * @return Place?
     */
    suspend operator fun invoke(place: Place): Place? {
        logger.i(tag, "Updating place [${place.id}]")
        return try {
            placeRepository.updatePlace(place)
        } catch (ex: Exception) {
            logger.e(tag, "Error while updating place [${place.id}]", ex)
            null
        }
    }
}
