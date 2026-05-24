package fr.stp.domain.usecase.placelist

import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.model.resource.Place
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Add place to placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AddPlaceToPlacelistUC(
    private val canAddPlaceToPlacelistUC: CanAddPlaceToPlacelistUC,
    private val placelistRepository: IPlacelistRepository,
    private val quotaLimits: IQuotaLimits,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) {
    private val tag = "Add_Place_To_Placelist_UC"

    /**
     * Add place to placelist
     *
     * @param placelistId Int
     * @param placeId Int
     */
    suspend operator fun invoke(placelistId: Int, placeId: Int): Place? {
        logger.i(tag, "Adding place [$placeId] to placelist [$placelistId]")
        return try {
            if (!canAddPlaceToPlacelistUC(placelistId)) {
                val limit = quotaLimits.maxPlacesByPlacelist()
                throw FunctionalException(stringProvider.maxPlaceByPlacelist(limit))
            }
            placelistRepository.addPlace(placelistId, placeId)
        } catch (ex: FunctionalException) {
            logger.i(tag, "Adding place to placelist failed : ${ex.message}", ex)
            throw ex
        } catch (ex: Exception) {
            logger.e(tag, "Error while adding place to placelist", ex)
            null
        }
    }
}
