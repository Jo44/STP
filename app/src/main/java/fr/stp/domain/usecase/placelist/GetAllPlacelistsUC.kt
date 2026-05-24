package fr.stp.domain.usecase.placelist

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.model.resource.Placelist
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Get all placelists use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GetAllPlacelistsUC(
    private val placelistRepository: IPlacelistRepository,
    private val logger: ILogger
) {
    private val tag = "Get_All_Placelists_UC"

    /**
     * Get all placelists according to filters
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @return List<Placelist>
     */
    suspend operator fun invoke(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType
    ): List<Placelist> {
        logger.i(tag, "Retrieving all placelists (with filters)")
        return try {
            placelistRepository.getPlacelists(
                mine = mine,
                category = category,
                type = type
            )
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving all placelists", ex)
            emptyList()
        }
    }
}
