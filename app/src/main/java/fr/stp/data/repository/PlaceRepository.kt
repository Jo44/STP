package fr.stp.data.repository

import fr.stp.data.datasource.inter.IPlaceDatasource
import fr.stp.data.mapper.toComment
import fr.stp.data.mapper.toCommentDTO
import fr.stp.data.mapper.toPhoto
import fr.stp.data.mapper.toPhotoDTO
import fr.stp.data.mapper.toPlace
import fr.stp.data.mapper.toPlaceDTO
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.model.resource.Photo
import fr.stp.domain.model.resource.Place
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IPlaceRepository

/**
 * Place repository implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class PlaceRepository(
    private val placeDataSource: IPlaceDatasource,
    private val logger: ILogger
) : IPlaceRepository {
    private val tag = "Place_Repository"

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
    override suspend fun getPlaces(
        mine: Boolean,
        category: EntityCategory,
        type: EntityType,
        fromLat: Double,
        fromLong: Double,
        toLat: Double,
        toLong: Double
    ): List<Place> {
        logger.i(tag, "Retrieving places")
        return placeDataSource.getPlaces(mine, category, type, fromLat, fromLong, toLat, toLong)
            ?.map { it.toPlace() }
            ?: emptyList()
    }

    /**
     * Get the place
     *
     * @param placeId Int
     * @return Place?
     */
    override suspend fun getPlace(placeId: Int): Place? {
        logger.i(tag, "Retrieving place [$placeId]")
        return placeDataSource.getPlace(placeId)?.toPlace()
    }

    /**
     * Count owner places
     *
     * @return Int
     */
    override suspend fun countOwnerPlaces(): Int {
        logger.i(tag, "Counting owner places")
        return placeDataSource.countOwnerPlaces()?.count ?: -1
    }

    /**
     * Add the place
     *
     * @param place Place
     * @return Place?
     */
    override suspend fun addPlace(place: Place): Place? {
        logger.i(tag, "Adding place")
        return placeDataSource.addPlace(place.toPlaceDTO())?.toPlace()
    }

    /**
     * Update the place
     *
     * @param place Place
     * @return Place?
     */
    override suspend fun updatePlace(place: Place): Place? {
        logger.i(tag, "Updating place [${place.id}]")
        return placeDataSource.updatePlace(place.toPlaceDTO())?.toPlace()
    }

    /**
     * Delete the place
     *
     * @param placeId Int
     * @return Place?
     */
    override suspend fun deletePlace(placeId: Int): Place? {
        logger.i(tag, "Deleting place [$placeId]")
        return placeDataSource.deletePlace(placeId)?.toPlace()
    }

    /**
     * Get all comments from the place
     *
     * @param placeId Int
     * @return List<Comment>
     */
    override suspend fun getComments(placeId: Int): List<Comment> {
        logger.i(tag, "Retrieving comments for place [$placeId]")
        return placeDataSource.getComments(placeId)?.map { it.toComment() } ?: emptyList()
    }

    /**
     * Count owner comment from the place
     *
     * @param placeId Int
     * @return Int
     */
    override suspend fun countOwnerComment(placeId: Int): Int {
        logger.i(tag, "Counting owner comment from place [$placeId]")
        return placeDataSource.countOwnerComment(placeId)?.count ?: -1
    }

    /**
     * Add the comment to the place
     *
     * @param placeId Int
     * @param comment Comment
     * @return Comment?
     */
    override suspend fun addComment(placeId: Int, comment: Comment): Comment? {
        logger.i(tag, "Adding comment to place [$placeId]")
        return placeDataSource.addComment(placeId, comment.toCommentDTO())?.toComment()
    }

    /**
     * Delete the comment from the place
     *
     * @param placeId Int
     * @param comment Comment
     * @return Comment?
     */
    override suspend fun deleteComment(placeId: Int, comment: Comment): Comment? {
        logger.i(tag, "Deleting comment from place [$placeId]")
        return placeDataSource.deleteComment(placeId, comment.toCommentDTO())?.toComment()
    }

    /**
     * Get all photos from the place
     *
     * @param placeId Int
     * @return List<Photo>
     */
    override suspend fun getPhotos(placeId: Int): List<Photo> {
        logger.i(tag, "Retrieving photos for place [$placeId]")
        return placeDataSource.getPhotos(placeId)?.map { it.toPhoto() } ?: emptyList()
    }

    /**
     * Count all photos from the place
     *
     * @param placeId Int
     * @return Int
     */
    override suspend fun countPhotos(placeId: Int): Int {
        logger.i(tag, "Counting all photos from place [$placeId]")
        return placeDataSource.countPhotos(placeId)?.count ?: -1
    }

    /**
     * Add the photo to the place
     *
     * @param placeId Int
     * @param photo Photo
     * @return Photo?
     */
    override suspend fun addPhoto(placeId: Int, photo: Photo): Photo? {
        logger.i(tag, "Adding photo to place [$placeId]")
        return placeDataSource.addPhoto(placeId, photo.toPhotoDTO())?.toPhoto()
    }

    /**
     * Delete the photo from the place
     *
     * @param placeId Int
     * @param photo Photo
     * @return Photo?
     */
    override suspend fun deletePhoto(placeId: Int, photo: Photo): Photo? {
        logger.i(tag, "Deleting photo from place [$placeId]")
        return placeDataSource.deletePhoto(placeId, photo.toPhotoDTO())?.toPhoto()
    }
}
