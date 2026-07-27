package fr.stp.domain.usecase.place

import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.model.resource.Place
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.platform.ILocalizer
import fr.stp.domain.repository.IPlaceRepository

/**
 * Add place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AddPlaceUC(
    private val canAddPlaceUC: CanAddPlaceUC,
    private val placeRepository: IPlaceRepository,
    private val quotaLimits: IQuotaLimits,
    private val stringProvider: ILocalizer,
    private val logger: ILogger
) {
    private val tag = "Add_Place_UC"

    /**
     * Add place
     *
     * @param place Place
     * @return Place?
     */
    suspend operator fun invoke(place: Place): Place? {
        logger.i(tag, "Adding place")
        return try {
            if (!canAddPlaceUC()) {
                val limit = quotaLimits.maxPlaces()
                throw FunctionalException(stringProvider.maxPlace(limit))
            }
            placeRepository.addPlace(place)
        } catch (_: Exception) {
            logger.e(tag, "Error while adding place")
            null
        }
    }
}
