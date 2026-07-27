package fr.stp.data.mapper

import fr.stp.data.model.dto.auth.APIStateDTO
import fr.stp.data.model.dto.auth.TokenDTO
import fr.stp.data.model.dto.auth.UserDTO
import fr.stp.data.model.dto.bugreport.BugReportDTO
import fr.stp.data.model.dto.resource.CommentDTO
import fr.stp.data.model.dto.resource.PhotoDTO
import fr.stp.data.model.dto.resource.PlaceDTO
import fr.stp.data.model.dto.resource.PlacelistDTO
import fr.stp.domain.model.auth.APIState
import fr.stp.domain.model.auth.Token
import fr.stp.domain.model.auth.User
import fr.stp.domain.model.bugreport.BugReport
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.model.resource.Photo
import fr.stp.domain.model.resource.Place
import fr.stp.domain.model.resource.Placelist

/**
 * DTO mappers
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */

/**
 * Map APIStateDTO to APIState
 *
 * @return APIState
 */
internal fun APIStateDTO.toAPIState(): APIState =
    APIState(online = online)

/**
 * Map TokenDTO to Token
 *
 * @return Token
 */
internal fun TokenDTO.toToken(): Token =
    Token(token = token)

/**
 * Map UserDTO to User
 *
 * @return User
 */
internal fun UserDTO.toUser(): User =
    User(
        name = name,
        email = email,
        isTouristOffice = tourist,
        refreshToken = refreshToken,
        stpt = stpt,
        jwt = jwt
    )

/**
 * Map BugReportDTO to BugReport
 *
 * @return BugReport
 */
internal fun BugReportDTO.toBugReport(): BugReport =
    BugReport(collected = collected, date = date)

/**
 * Map CommentDTO to Comment
 *
 * @return Comment
 */
internal fun CommentDTO.toComment(): Comment =
    Comment(
        id = id,
        owner = owner,
        rating = rating,
        message = message,
        creationDate = creationDate
    )

/**
 * Map Comment to CommentDTO
 *
 * @return CommentDTO
 */
internal fun Comment.toCommentDTO(): CommentDTO =
    CommentDTO(
        id = id,
        owner = owner,
        rating = rating,
        message = message,
        creationDate = creationDate
    )

/**
 * Map PhotoDTO to Photo
 *
 * @return Photo
 */
internal fun PhotoDTO.toPhoto(): Photo =
    Photo(
        id = id,
        placeId = placeId,
        url = url,
        description = description,
        uploadDate = uploadDate
    )

/**
 * Map Photo to PhotoDTO
 *
 * @return PhotoDTO
 */
internal fun Photo.toPhotoDTO(): PhotoDTO =
    PhotoDTO(
        id = id,
        placeId = placeId,
        url = url,
        description = description,
        uploadDate = uploadDate
    )

/**
 * Map PlaceDTO to Place
 *
 * @return Place
 */
internal fun PlaceDTO.toPlace(): Place =
    Place(
        id = id,
        latitude = latitude,
        longitude = longitude,
        owner = owner,
        visibility = visibility,
        category = category,
        type = type,
        totalComments = totalComments,
        rating = rating,
        totalPhotos = totalPhotos,
        title = title,
        description = description,
        openingHours = openingHours,
        creationDate = creationDate,
        lastUpdate = lastUpdate,
        comments = comments.map { it.toComment() },
        photos = photos.map { it.toPhoto() }
    )

/**
 * Map Place to PlaceDTO
 *
 * @return PlaceDTO
 */
internal fun Place.toPlaceDTO(): PlaceDTO =
    PlaceDTO(
        id = id,
        latitude = latitude,
        longitude = longitude,
        owner = owner,
        visibility = visibility,
        category = category,
        type = type,
        totalComments = totalComments,
        rating = rating,
        totalPhotos = totalPhotos,
        title = title,
        description = description,
        openingHours = openingHours,
        creationDate = creationDate,
        lastUpdate = lastUpdate,
        comments = comments.map { it.toCommentDTO() },
        photos = photos.map { it.toPhotoDTO() }
    )

/**
 * Map PlacelistDTO to Placelist
 *
 * @return Placelist
 */
internal fun PlacelistDTO.toPlacelist(): Placelist =
    Placelist(
        id = id,
        owner = owner,
        visibility = visibility,
        category = category,
        type = type,
        totalComments = totalComments,
        rating = rating,
        totalPlaces = totalPlaces,
        title = title,
        description = description,
        creationDate = creationDate,
        lastUpdate = lastUpdate,
        places = places.map { it.toPlace() },
        comments = comments.map { it.toComment() }
    )

/**
 * Map Placelist to PlacelistDTO
 *
 * @return PlacelistDTO
 */
internal fun Placelist.toPlacelistDTO(): PlacelistDTO =
    PlacelistDTO(
        id = id,
        owner = owner,
        visibility = visibility,
        category = category,
        type = type,
        totalComments = totalComments,
        rating = rating,
        totalPlaces = totalPlaces,
        title = title,
        description = description,
        creationDate = creationDate,
        lastUpdate = lastUpdate,
        places = places.map { it.toPlaceDTO() },
        comments = comments.map { it.toCommentDTO() }
    )
