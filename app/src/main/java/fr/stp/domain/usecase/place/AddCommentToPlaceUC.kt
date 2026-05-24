package fr.stp.domain.usecase.place

import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.repository.IPlaceRepository

/**
 * Add comment to place use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AddCommentToPlaceUC(
    private val canAddCommentToPlaceUC: CanAddCommentToPlaceUC,
    private val placeRepository: IPlaceRepository,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) {
    private val tag = "Add_Comment_To_Place_UC"

    /**
     * Add comment to place
     *
     * @param placeId Int
     * @param comment Comment
     * @return Comment?
     */
    suspend operator fun invoke(placeId: Int, comment: Comment): Comment? {
        logger.i(tag, "Adding comment to place [$placeId]")
        return try {
            if (!canAddCommentToPlaceUC(placeId)) {
                throw FunctionalException(stringProvider.alreadyCommentedPlace())
            }
            placeRepository.addComment(placeId, comment)
        } catch (ex: FunctionalException) {
            logger.i(tag, "Adding comment failed : ${ex.message}", ex)
            throw ex
        } catch (ex: Exception) {
            logger.e(tag, "Error while adding comment", ex)
            null
        }
    }
}
