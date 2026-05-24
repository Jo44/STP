package fr.stp.domain.usecase.placelist

import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.model.resource.Placelist
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Add placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AddPlacelistUC(
    private val canAddPlacelistUC: CanAddPlacelistUC,
    private val placelistRepository: IPlacelistRepository,
    private val quotaLimits: IQuotaLimits,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) {
    private val tag = "Add_Placelist_UC"

    /**
     * Add placelist
     *
     * @param placelist Placelist
     * @return Placelist?
     */
    suspend operator fun invoke(placelist: Placelist): Placelist? {
        logger.i(tag, "Adding placelist")
        return try {
            if (!canAddPlacelistUC()) {
                val limit = quotaLimits.maxPlacelists()
                throw FunctionalException(stringProvider.maxPlacelist(limit))
            }
            placelistRepository.addPlacelist(placelist)
        } catch (ex: FunctionalException) {
            logger.i(tag, "Adding placelist failed : ${ex.message}", ex)
            throw ex
        } catch (ex: Exception) {
            logger.e(tag, "Error while adding placelist", ex)
            null
        }
    }
}
