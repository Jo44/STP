package fr.stp.data.datasource.inter

import fr.stp.data.model.dto.resource.CommentDTO
import fr.stp.data.model.dto.resource.CountDTO
import fr.stp.data.model.dto.resource.PhotoDTO
import fr.stp.data.model.dto.resource.PlaceDTO
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Place datasource interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IPlaceDatasource {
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
    suspend fun getPlaces(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType,
        fromLat: Double,
        fromLong: Double,
        toLat: Double,
        toLong: Double
    ): List<PlaceDTO>?

    /**
     * Get the place
     *
     * @param placeId Int
     * @return PlaceDTO?
     */
    suspend fun getPlace(placeId: Int): PlaceDTO?

    /**
     * Count owner places
     *
     * @return CountDTO?
     */
    suspend fun countOwnerPlaces(): CountDTO?

    /**
     * Add the place
     *
     * @param placeDTO PlaceDTO
     * @return PlaceDTO?
     */
    suspend fun addPlace(placeDTO: PlaceDTO): PlaceDTO?

    /**
     * Update the place
     *
     * @param placeDTO PlaceDTO
     * @return PlaceDTO?
     */
    suspend fun updatePlace(placeDTO: PlaceDTO): PlaceDTO?

    /**
     * Delete the place
     *
     * @param placeId Int
     * @return PlaceDTO?
     */
    suspend fun deletePlace(placeId: Int): PlaceDTO?

    /**
     * Get all comments from the place
     *
     * @param placeId Int
     * @return List<CommentDTO>?
     */
    suspend fun getComments(placeId: Int): List<CommentDTO>?

    /**
     * Count owner comment from the place
     *
     * @param placeId Int
     * @return CountDTO?
     */
    suspend fun countOwnerComment(placeId: Int): CountDTO?

    /**
     * Add the comment to the place
     *
     * @param placeId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    suspend fun addComment(placeId: Int, commentDTO: CommentDTO): CommentDTO?

    /**
     * Delete the comment from the place
     *
     * @param placeId Int
     * @param commentDTO CommentDTO
     * @return CommentDTO?
     */
    suspend fun deleteComment(placeId: Int, commentDTO: CommentDTO): CommentDTO?

    /**
     * Get all photos from the place
     *
     * @param placeId Int
     * @return List<PhotoDTO>?
     */
    suspend fun getPhotos(placeId: Int): List<PhotoDTO>?

    /**
     * Count all photos from the place
     *
     * @param placeId Int
     * @return CountDTO?
     */
    suspend fun countPhotos(placeId: Int): CountDTO?

    /**
     * Add the photo to the place
     *
     * @param placeId Int
     * @param photoDTO PhotoDTO
     * @return PhotoDTO?
     */
    suspend fun addPhoto(placeId: Int, photoDTO: PhotoDTO): PhotoDTO?

    /**
     * Delete the photo from the place
     *
     * @param placeId Int
     * @param photoDTO PhotoDTO
     * @return PhotoDTO?
     */
    suspend fun deletePhoto(placeId: Int, photoDTO: PhotoDTO): PhotoDTO?
}
