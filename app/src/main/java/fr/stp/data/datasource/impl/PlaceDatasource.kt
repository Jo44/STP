package fr.stp.data.datasource.impl

import fr.stp.data.datasource.inter.IPlaceDatasource
import fr.stp.data.model.dto.resource.CommentDTO
import fr.stp.data.model.dto.resource.CountDTO
import fr.stp.data.model.dto.resource.PhotoDTO
import fr.stp.data.model.dto.resource.PlaceDTO
import fr.stp.data.service.IAPIEndpoints
import fr.stp.data.service.IAPIService
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Place datasource implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class PlaceDatasource(
    private val endpoint: IAPIEndpoints,
    private val service: IAPIService
) : IPlaceDatasource {
    /**
     * Get all places (according to parameters)
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @param fromLat Double
     * @param fromLong Double
     * @param toLat Double
     * @param toLong Double
     * @return List<PlaceDTO>?
     */
    override suspend fun getPlaces(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType,
        fromLat: Double,
        fromLong: Double,
        toLat: Double,
        toLong: Double
    ): List<PlaceDTO>? =
        service.call { endpoint.getPlaces(mine, category, type, fromLat, toLat, fromLong, toLong) }

    /**
     * Get the place
     *
     * @param placeId Int
     * @return PlaceDTO?
     */
    override suspend fun getPlace(placeId: Int): PlaceDTO? =
        service.call { endpoint.getPlace(placeId) }

    /**
     * Count owner places
     *
     * @return CountDTO?
     */
    override suspend fun countOwnerPlaces(): CountDTO? =
        service.call { endpoint.countOwnerPlaces() }

    /**
     * Add the place
     *
     * @param placeDTO PlaceDTO
     * @return PlaceDTO?
     */
    override suspend fun addPlace(placeDTO: PlaceDTO): PlaceDTO? =
        service.call { endpoint.addPlace(placeDTO) }

    /**
     * Update the place
     *
     * @param placeDTO PlaceDTO
     * @return PlaceDTO?
     */
    override suspend fun updatePlace(placeDTO: PlaceDTO): PlaceDTO? =
        service.call { endpoint.updatePlace(placeDTO) }

    /**
     * Delete the place
     *
     * @param placeId Int
     * @return PlaceDTO?
     */
    override suspend fun deletePlace(placeId: Int): PlaceDTO? =
        service.call { endpoint.deletePlace(placeId) }

    /**
     * Get all comments from the place
     *
     * @param placeId Int
     * @return List<CommentDTO>?
     */
    override suspend fun getComments(placeId: Int): List<CommentDTO>? =
        service.call { endpoint.getCommentsFromPlace(placeId) }

    /**
     * Count owner comment from the place
     *
     * @param placeId Int
     * @return CountDTO?
     */
    override suspend fun countOwnerComment(placeId: Int): CountDTO? =
        service.call { endpoint.countOwnerCommentFromPlace(placeId) }

    /**
     * Add the comment to the place
     *
     * @param placeId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    override suspend fun addComment(placeId: Int, commentDTO: CommentDTO): CommentDTO? =
        service.call { endpoint.addCommentToPlace(placeId, commentDTO) }

    /**
     * Delete the comment from the place
     *
     * @param placeId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    override suspend fun deleteComment(placeId: Int, commentDTO: CommentDTO): CommentDTO? =
        service.call { endpoint.deleteCommentFromPlace(placeId, commentDTO) }

    /**
     * Get all photos from the place
     *
     * @param placeId Int
     * @return List<PhotoDTO>?
     */
    override suspend fun getPhotos(placeId: Int): List<PhotoDTO>? =
        service.call { endpoint.getPhotosFromPlace(placeId) }

    /**
     * Count all photos from the place
     *
     * @param placeId Int
     * @return CountDTO?
     */
    override suspend fun countPhotos(placeId: Int): CountDTO? =
        service.call { endpoint.countPhotosFromPlace(placeId) }

    /**
     * Add the photo to the place
     *
     * @param placeId Int
     * @param photoDTO PhotoDTO
     * @return PhotoDTO?
     */
    override suspend fun addPhoto(placeId: Int, photoDTO: PhotoDTO): PhotoDTO? =
        service.call { endpoint.addPhotoToPlace(placeId, photoDTO) }

    /**
     * Delete the photo from the place
     *
     * @param placeId Int
     * @param photoDTO PhotoDTO
     * @return PhotoDTO?
     */
    override suspend fun deletePhoto(placeId: Int, photoDTO: PhotoDTO): PhotoDTO? =
        service.call { endpoint.deletePhotoFromPlace(placeId, photoDTO) }
}
