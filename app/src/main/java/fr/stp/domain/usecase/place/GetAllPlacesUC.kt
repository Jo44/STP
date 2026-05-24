package fr.stp.domain.usecase.place

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.model.resource.Place
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlaceRepository

/**
 * Get all places use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GetAllPlacesUC(
    private val placeRepository: IPlaceRepository,
    private val logger: ILogger
) {
    private val tag = "Get_All_Places_UC"

    /**
     * Get all places according to filters and map bounds
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @param fromLat Double
     * @param fromLong Double
     * @param toLat Double
     * @param toLong Double
     * @return List<Place>
     */
    suspend operator fun invoke(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType,
        fromLat: Double,
        fromLong: Double,
        toLat: Double,
        toLong: Double
    ): List<Place> {
        logger.i(tag, "Retrieving all places (with filters)")
        return try {
            placeRepository.getPlaces(
                mine = mine,
                category = category,
                type = type,
                fromLat = fromLat,
                fromLong = fromLong,
                toLat = toLat,
                toLong = toLong
            )
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving all places", ex)
            emptyList()
        }
    }
}
