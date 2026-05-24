package fr.stp.domain.usecase.placelist

import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Add comment to placelist use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AddCommentToPlacelistUC(
    private val canAddCommentToPlacelistUC: CanAddCommentToPlacelistUC,
    private val placelistRepository: IPlacelistRepository,
    private val stringProvider: IStringProvider,
    private val logger: ILogger
) {
    private val tag = "Add_Comment_To_Placelist_UC"

    /**
     * Add comment to placelist
     *
     * @param placelistId Int
     * @param comment Comment
     * @return Comment?
     */
    suspend operator fun invoke(placelistId: Int, comment: Comment): Comment? {
        logger.i(tag, "Adding comment to placelist [$placelistId]")
        return try {
            if (!canAddCommentToPlacelistUC(placelistId)) {
                throw FunctionalException(stringProvider.alreadyCommentedPlacelist())
            }
            placelistRepository.addComment(placelistId, comment)
        } catch (ex: FunctionalException) {
            logger.i(tag, "Adding comment failed : ${ex.message}", ex)
            throw ex
        } catch (ex: Exception) {
            logger.e(tag, "Error while adding comment", ex)
            null
        }
    }
}
