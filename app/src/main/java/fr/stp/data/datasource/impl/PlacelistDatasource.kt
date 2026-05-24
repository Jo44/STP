package fr.stp.data.datasource.impl

import fr.stp.data.datasource.inter.IPlacelistDatasource
import fr.stp.data.model.dto.resource.CommentDTO
import fr.stp.data.model.dto.resource.CountDTO
import fr.stp.data.model.dto.resource.PlaceDTO
import fr.stp.data.model.dto.resource.PlacelistDTO
import fr.stp.data.service.IAPIEndpoints
import fr.stp.data.service.IAPIService
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Placelist datasource implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class PlacelistDatasource(
    private val endpoint: IAPIEndpoints,
    private val service: IAPIService
) : IPlacelistDatasource {
    /**
     * Get all placelists (according to parameters)
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @return List<PlacelistDTO>?
     */
    override suspend fun getPlacelists(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType
    ): List<PlacelistDTO>? =
        service.call { endpoint.getPlacelists(mine, category, type) }

    /**
     * Get the placelist
     *
     * @param placelistId Int
     * @return PlacelistDTO?
     */
    override suspend fun getPlacelist(placelistId: Int): PlacelistDTO? =
        service.call { endpoint.getPlacelist(placelistId) }

    /**
     * Count owner placelists
     *
     * @return CountDTO?
     */
    override suspend fun countOwnerPlacelists(): CountDTO? =
        service.call { endpoint.countOwnerPlacelists() }

    /**
     * Add the placelist
     *
     * @param placelistDTO PlacelistDTO
     * @return PlacelistDTO?
     */
    override suspend fun addPlacelist(placelistDTO: PlacelistDTO): PlacelistDTO? =
        service.call { endpoint.addPlacelist(placelistDTO) }

    /**
     * Update the placelist
     *
     * @param placelistDTO PlacelistDTO
     * @return PlacelistDTO?
     */
    override suspend fun updatePlacelist(placelistDTO: PlacelistDTO): PlacelistDTO? =
        service.call { endpoint.updatePlacelist(placelistDTO) }

    /**
     * Delete the placelist
     *
     * @param placelistId Int
     * @return PlacelistDTO?
     */
    override suspend fun deletePlacelist(placelistId: Int): PlacelistDTO? =
        service.call { endpoint.deletePlacelist(placelistId) }

    /**
     * Get all comments from the placelist
     *
     * @param placelistId Int
     * @return List<CommentDTO>?
     */
    override suspend fun getComments(placelistId: Int): List<CommentDTO>? =
        service.call { endpoint.getCommentsFromPlacelist(placelistId) }

    /**
     * Count owner comment from the placelist
     *
     * @param placelistId Int
     * @return CountDTO?
     */
    override suspend fun countOwnerComment(placelistId: Int): CountDTO? =
        service.call { endpoint.countOwnerCommentFromPlacelist(placelistId) }

    /**
     * Add the comment to the placelist
     *
     * @param placelistId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    override suspend fun addComment(placelistId: Int, commentDTO: CommentDTO): CommentDTO? =
        service.call { endpoint.addCommentToPlacelist(placelistId, commentDTO) }

    /**
     * Delete the comment from the placelist
     *
     * @param placelistId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    override suspend fun deleteComment(placelistId: Int, commentDTO: CommentDTO): CommentDTO? =
        service.call { endpoint.deleteCommentFromPlacelist(placelistId, commentDTO) }

    /**
     * Count all places in the placelist
     *
     * @param placelistId Int
     * @return CountDTO?
     */
    override suspend fun countPlacesInPlacelist(placelistId: Int): CountDTO? =
        service.call { endpoint.countPlacesInPlacelist(placelistId) }

    /**
     * Add the place to the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return PlaceDTO?
     */
    override suspend fun addPlace(placelistId: Int, placeId: Int): PlaceDTO? =
        service.call { endpoint.addPlaceToPlacelist(placelistId, placeId) }

    /**
     * Remove the place from the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return PlaceDTO?
     */
    override suspend fun removePlace(placelistId: Int, placeId: Int): PlaceDTO? =
        service.call { endpoint.removePlaceFromPlacelist(placelistId, placeId) }
}
