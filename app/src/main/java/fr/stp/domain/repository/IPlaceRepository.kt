package fr.stp.domain.repository

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.model.resource.Photo
import fr.stp.domain.model.resource.Place

/**
 * Place repository interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IPlaceRepository {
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
     * @return List<Place>
     */
    suspend fun getPlaces(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType,
        fromLat: Double,
        fromLong: Double,
        toLat: Double,
        toLong: Double
    ): List<Place>

    /**
     * Get the place
     *
     * @param placeId Int
     * @return Place?
     */
    suspend fun getPlace(placeId: Int): Place?

    /**
     * Count owner places
     *
     * @return Int
     */
    suspend fun countOwnerPlaces(): Int

    /**
     * Add the place
     *
     * @param place Place
     * @return Place?
     */
    suspend fun addPlace(place: Place): Place?

    /**
     * Update the place
     *
     * @param place Place
     * @return Place?
     */
    suspend fun updatePlace(place: Place): Place?

    /**
     * Delete the place
     *
     * @param placeId Int
     * @return Place?
     */
    suspend fun deletePlace(placeId: Int): Place?

    /**
     * Get all comments from the place
     *
     * @param placeId Int
     * @return List<Comment>
     */
    suspend fun getComments(placeId: Int): List<Comment>

    /**
     * Count owner comment from the place
     *
     * @param placeId Int
     * @return Int
     */
    suspend fun countOwnerComment(placeId: Int): Int

    /**
     * Add the comment to the place
     *
     * @param placeId Int
     * @param comment Comment
     * @return Comment?
     */
    suspend fun addComment(placeId: Int, comment: Comment): Comment?

    /**
     * Delete the comment from the place
     *
     * @param placeId Int
     * @param comment Comment
     * @return Comment?
     */
    suspend fun deleteComment(placeId: Int, comment: Comment): Comment?

    /**
     * Get all photos from the place
     *
     * @param placeId Int
     * @return List<Photo>
     */
    suspend fun getPhotos(placeId: Int): List<Photo>

    /**
     * Count all photos from the place
     *
     * @param placeId Int
     * @return Int
     */
    suspend fun countPhotos(placeId: Int): Int

    /**
     * Add the photo to the place
     *
     * @param placeId Int
     * @param photo Photo
     * @return Photo?
     */
    suspend fun addPhoto(placeId: Int, photo: Photo): Photo?

    /**
     * Delete the photo from the place
     *
     * @param placeId Int
     * @param photo Photo
     * @return Photo?
     */
    suspend fun deletePhoto(placeId: Int, photo: Photo): Photo?
}
