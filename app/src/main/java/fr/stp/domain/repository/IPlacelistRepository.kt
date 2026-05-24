package fr.stp.domain.repository

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.model.resource.Place
import fr.stp.domain.model.resource.Placelist

/**
 * Placelist repository interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IPlacelistRepository {
    /**
     * Get all placelists (according to parameters)
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @return List<Placelist>
     */
    suspend fun getPlacelists(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType
    ): List<Placelist>

    /**
     * Get the placelist
     *
     * @param placelistId Int
     * @return Placelist?
     */
    suspend fun getPlacelist(placelistId: Int): Placelist?

    /**
     * Count owner placelists
     *
     * @return Int
     */
    suspend fun countOwnerPlacelists(): Int

    /**
     * Add the placelist
     *
     * @param placelist Placelist
     * @return Placelist?
     */
    suspend fun addPlacelist(placelist: Placelist): Placelist?

    /**
     * Update the placelist
     *
     * @param placelist Placelist
     * @return Placelist?
     */
    suspend fun updatePlacelist(placelist: Placelist): Placelist?

    /**
     * Delete the placelist
     *
     * @param placelistId Int
     * @return Placelist?
     */
    suspend fun deletePlacelist(placelistId: Int): Placelist?

    /**
     * Get all comments from the placelist
     *
     * @param placelistId Int
     * @return List<Comment>
     */
    suspend fun getComments(placelistId: Int): List<Comment>

    /**
     * Count owner comment from the placelist
     *
     * @param placelistId Int
     * @return Int
     */
    suspend fun countOwnerComment(placelistId: Int): Int

    /**
     * Add the comment to the placelist
     *
     * @param placelistId Int
     * @param comment Comment
     * @return Comment?
     */
    suspend fun addComment(placelistId: Int, comment: Comment): Comment?

    /**
     * Delete the comment from the placelist
     *
     * @param placelistId Int
     * @param comment Comment
     * @return Comment?
     */
    suspend fun deleteComment(placelistId: Int, comment: Comment): Comment?

    /**
     * Count all places in the placelist
     *
     * @param placelistId Int
     * @return Int
     */
    suspend fun countPlacesInPlacelist(placelistId: Int): Int

    /**
     * Add the place to the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return Place?
     */
    suspend fun addPlace(placelistId: Int, placeId: Int): Place?

    /**
     * Remove the place from the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return Place?
     */
    suspend fun removePlace(placelistId: Int, placeId: Int): Place?
}
