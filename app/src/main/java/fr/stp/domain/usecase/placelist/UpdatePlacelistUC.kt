package fr.stp.domain.usecase.placelist

import fr.stp.domain.model.resource.Placelist
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Update placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class UpdatePlacelistUC(
    private val placelistRepository: IPlacelistRepository,
    private val logger: ILogger
) {
    private val tag = "Update_Placelist_UC"

    /**
     * Update placelist
     *
     * @param placelist Placelist
     * @return Placelist?
     */
    suspend operator fun invoke(placelist: Placelist): Placelist? {
        logger.i(tag, "Updating placelist [${placelist.id}]")
        return try {
            placelistRepository.updatePlacelist(placelist)
        } catch (ex: Exception) {
            logger.e(tag, "Error while updating placelist [${placelist.id}]", ex)
            null
        }
    }
}
