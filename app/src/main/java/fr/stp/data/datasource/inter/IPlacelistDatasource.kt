package fr.stp.data.datasource.inter

import fr.stp.data.model.dto.resource.CommentDTO
import fr.stp.data.model.dto.resource.CountDTO
import fr.stp.data.model.dto.resource.PlaceDTO
import fr.stp.data.model.dto.resource.PlacelistDTO
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Placelist datasource interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IPlacelistDatasource {
    /**
     * Get all placelists (according to parameters)
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @return List<PlacelistDTO>?
     */
    suspend fun getPlacelists(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType
    ): List<PlacelistDTO>?

    /**
     * Get the placelist
     *
     * @param placelistId Int
     * @return PlacelistDTO?
     */
    suspend fun getPlacelist(placelistId: Int): PlacelistDTO?

    /**
     * Count owner placelists
     *
     * @return CountDTO?
     */
    suspend fun countOwnerPlacelists(): CountDTO?

    /**
     * Add the placelist
     *
     * @param placelistDTO PlacelistDTO
     * @return PlacelistDTO?
     */
    suspend fun addPlacelist(placelistDTO: PlacelistDTO): PlacelistDTO?

    /**
     * Update the placelist
     *
     * @param placelistDTO PlacelistDTO
     * @return PlacelistDTO?
     */
    suspend fun updatePlacelist(placelistDTO: PlacelistDTO): PlacelistDTO?

    /**
     * Delete the placelist
     *
     * @param placelistId Int
     * @return PlacelistDTO?
     */
    suspend fun deletePlacelist(placelistId: Int): PlacelistDTO?

    /**
     * Get all comments from the placelist
     *
     * @param placelistId Int
     * @return List<CommentDTO>?
     */
    suspend fun getComments(placelistId: Int): List<CommentDTO>?

    /**
     * Count owner comment from the placelist
     *
     * @param placelistId Int
     * @return CountDTO?
     */
    suspend fun countOwnerComment(placelistId: Int): CountDTO?

    /**
     * Add the comment to the placelist
     *
     * @param placelistId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    suspend fun addComment(placelistId: Int, commentDTO: CommentDTO): CommentDTO?

    /**
     * Delete the comment from the placelist
     *
     * @param placelistId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    suspend fun deleteComment(placelistId: Int, commentDTO: CommentDTO): CommentDTO?

    /**
     * Count all places in the placelist
     *
     * @param placelistId Int
     * @return CountDTO?
     */
    suspend fun countPlacesInPlacelist(placelistId: Int): CountDTO?

    /**
     * Add the place to the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return PlaceDTO?
     */
    suspend fun addPlace(placelistId: Int, placeId: Int): PlaceDTO?

    /**
     * Remove the place from the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return PlaceDTO?
     */
    suspend fun removePlace(placelistId: Int, placeId: Int): PlaceDTO?
}
