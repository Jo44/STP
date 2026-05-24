package fr.stp.domain.usecase.place

import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.model.resource.Photo
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.repository.IPlaceRepository

/**
 * Add photo to place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AddPhotoToPlaceUC(
    private val canAddPhotoToPlaceUC: CanAddPhotoToPlaceUC,
    private val placeRepository: IPlaceRepository,
    private val quotaLimits: IQuotaLimits,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) {
    private val tag = "Add_Photo_To_Place_UC"

    /**
     * Add photo to place
     *
     * @param placeId Int
     * @param photo Photo
     * @return Photo?
     */
    suspend operator fun invoke(placeId: Int, photo: Photo): Photo? {
        logger.i(tag, "Adding photo to place [$placeId]")
        return try {
            if (!canAddPhotoToPlaceUC(placeId)) {
                val limit = quotaLimits.maxPhotosByPlace()
                throw FunctionalException(stringProvider.maxPhoto(limit))
            }
            placeRepository.addPhoto(placeId, photo)
        } catch (ex: FunctionalException) {
            logger.i(tag, "Adding photo failed : ${ex.message}", ex)
            throw ex
        } catch (ex: Exception) {
            logger.e(tag, "Error while adding photo", ex)
            null
        }
    }
}
