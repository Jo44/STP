package fr.stp.data.repository

import fr.stp.data.datasource.inter.IPlacelistDatasource
import fr.stp.data.mapper.toComment
import fr.stp.data.mapper.toCommentDTO
import fr.stp.data.mapper.toPlace
import fr.stp.data.mapper.toPlacelist
import fr.stp.data.mapper.toPlacelistDTO
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.model.resource.Place
import fr.stp.domain.model.resource.Placelist
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlacelistRepository

/**
 * Placelist repository implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class PlacelistRepository(
    private val placelistDataSource: IPlacelistDatasource,
    private val logger: ILogger
) : IPlacelistRepository {
    private val tag = "Placelist_Repository"

    /**
     * Get all placelists (according to parameters)
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @return List<Placelist>
     */
    override suspend fun getPlacelists(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType
    ): List<Placelist> {
        logger.i(tag, "Retrieving placelists")
        return placelistDataSource.getPlacelists(mine, category, type)
            ?.map { it.toPlacelist() }
            ?: emptyList()
    }

    /**
     * Get the placelist
     *
     * @param placelistId Int
     * @return Placelist?
     */
    override suspend fun getPlacelist(placelistId: Int): Placelist? {
        logger.i(tag, "Retrieving placelist [$placelistId]")
        return placelistDataSource.getPlacelist(placelistId)?.toPlacelist()
    }

    /**
     * Count owner placelists
     *
     * @return Int
     */
    override suspend fun countOwnerPlacelists(): Int {
        logger.i(tag, "Counting owner placelists")
        return placelistDataSource.countOwnerPlacelists()?.count ?: -1
    }

    /**
     * Add the placelist
     *
     * @param placelist Placelist
     * @return Placelist?
     */
    override suspend fun addPlacelist(placelist: Placelist): Placelist? {
        logger.i(tag, "Adding placelist")
        return placelistDataSource.addPlacelist(placelist.toPlacelistDTO())?.toPlacelist()
    }

    /**
     * Update the placelist
     *
     * @param placelist Placelist
     * @return Placelist?
     */
    override suspend fun updatePlacelist(placelist: Placelist): Placelist? {
        logger.i(tag, "Updating placelist [${placelist.id}]")
        return placelistDataSource.updatePlacelist(placelist.toPlacelistDTO())?.toPlacelist()
    }

    /**
     * Delete the placelist
     *
     * @param placelistId Int
     * @return Placelist?
     */
    override suspend fun deletePlacelist(placelistId: Int): Placelist? {
        logger.i(tag, "Deleting placelist [$placelistId]")
        return placelistDataSource.deletePlacelist(placelistId)?.toPlacelist()
    }

    /**
     * Get all comments from the placelist
     *
     * @param placelistId Int
     * @return List<Comment>
     */
    override suspend fun getComments(placelistId: Int): List<Comment> {
        logger.i(tag, "Retrieving comments for placelist [$placelistId]")
        return placelistDataSource.getComments(placelistId)?.map { it.toComment() }
            ?: emptyList()
    }

    /**
     * Count owner comment from the placelist
     *
     * @param placelistId Int
     * @return Int
     */
    override suspend fun countOwnerComment(placelistId: Int): Int {
        logger.i(tag, "Counting owned comment from placelist [$placelistId]")
        return placelistDataSource.countOwnerComment(placelistId)?.count ?: -1
    }

    /**
     * Add the comment to the placelist
     *
     * @param placelistId Int
     * @param comment Comment
     * @return Comment?
     */
    override suspend fun addComment(
        placelistId: Int,
        comment: Comment
    ): Comment? {
        logger.i(tag, "Adding comment to placelist [$placelistId]")
        return placelistDataSource.addComment(placelistId, comment.toCommentDTO())
            ?.toComment()
    }

    /**
     * Delete the comment from the placelist
     *
     * @param placelistId Int
     * @param comment Comment
     * @return Comment?
     */
    override suspend fun deleteComment(
        placelistId: Int,
        comment: Comment
    ): Comment? {
        logger.i(tag, "Deleting comment from placelist [$placelistId]")
        return placelistDataSource.deleteComment(placelistId, comment.toCommentDTO())
            ?.toComment()
    }

    /**
     * Count all places in the placelist
     *
     * @param placelistId Int
     * @return Int
     */
    override suspend fun countPlacesInPlacelist(placelistId: Int): Int {
        logger.i(tag, "Counting places in placelist [$placelistId]")
        return placelistDataSource.countPlacesInPlacelist(placelistId)?.count ?: -1
    }

    /**
     * Add the place to the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return Place?
     */
    override suspend fun addPlace(placelistId: Int, placeId: Int): Place? {
        logger.i(tag, "Adding place [$placeId] to placelist [$placelistId]")
        return placelistDataSource.addPlace(placelistId, placeId)?.toPlace()
    }

    /**
     * Remove the place from the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return Place?
     */
    override suspend fun removePlace(placelistId: Int, placeId: Int): Place? {
        logger.i(tag, "Removing place [$placeId] from placelist [$placelistId]")
        return placelistDataSource.removePlace(placelistId, placeId)?.toPlace()
    }
}
