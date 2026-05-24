package fr.stp.domain.usecase.placelist

import fr.stp.domain.model.resource.Placelist
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Get placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GetPlacelistUC(
    private val placelistRepository: IPlacelistRepository,
    private val logger: ILogger
) {
    private val tag = "Get_Placelist_UC"

    /**
     * Get placelist
     *
     * @param placelistId Int
     * @return Placelist?
     */
    suspend operator fun invoke(placelistId: Int): Placelist? {
        logger.i(tag, "Retrieving placelist [$placelistId]")
        return try {
            placelistRepository.getPlacelist(placelistId)
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving placelist [$placelistId]", ex)
            null
        }
    }
}
