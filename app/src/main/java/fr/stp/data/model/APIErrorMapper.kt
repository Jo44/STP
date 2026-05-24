package fr.stp.data.model

import android.content.Context
import fr.stp.R
import fr.stp.data.exception.AlreadyAssociatedException
import fr.stp.data.exception.AlreadyCommentedPlaceException
import fr.stp.data.exception.AlreadyCommentedPlacelistException
import fr.stp.data.exception.AlreadyExistUserException
import fr.stp.data.exception.InvalidRequestException
import fr.stp.data.exception.InvalidTokenException
import fr.stp.data.exception.MaxPhotoException
import fr.stp.data.exception.MaxPlaceByPlacelistException
import fr.stp.data.exception.MaxPlaceException
import fr.stp.data.exception.MaxPlacelistException
import fr.stp.data.exception.NotAssociatedException
import fr.stp.data.exception.NotExistCommentException
import fr.stp.data.exception.NotExistPhotoException
import fr.stp.data.exception.NotExistPlaceException
import fr.stp.data.exception.NotExistPlacelistException
import fr.stp.data.exception.NotExistUserException
import fr.stp.data.exception.UnrecognizedUserException
import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.exception.TechnicalException
import fr.stp.domain.exception.UnknownException
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IUserPreference

/**
 * API error mapper implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class APIErrorMapper(
    private val userPreference: IUserPreference,
    private val logger: ILogger
) : IAPIErrorMapper {
    private val tag = "API_Error_Mapper"

    /**
     * Build exception that match API error code
     *
     * @param code String
     * @param message String
     * @param context Context
     * @return Exception
     */
    override suspend fun getExceptionForCode(
        code: String,
        message: String,
        context: Context
    ): Exception {
        var foundException: Exception
        logger.i(tag, "API error : $code - $message")
        // Read tourist office flag to apply correct limits
        val isTouristOffice = userPreference.isTouristOffice()
        // Apply special handling for quota-related errors
        when (code) {
            // Maximum number of places for the current account type
            "MAX_PLACES" -> {
                val limitResId = if (isTouristOffice)
                    R.integer.limit_tourist_max_places
                else
                    R.integer.limit_user_max_places
                val limit = context.resources.getInteger(limitResId)
                foundException =
                    MaxPlaceException(context.getString(R.string.exception_max_place, limit))
            }
            // Maximum number of placelists for the current account type
            "MAX_PLACELISTS" -> {
                val limitResId = if (isTouristOffice)
                    R.integer.limit_tourist_max_placelists
                else
                    R.integer.limit_user_max_placelists
                val limit = context.resources.getInteger(limitResId)
                foundException = MaxPlacelistException(
                    context.getString(
                        R.string.exception_max_placelist,
                        limit
                    )
                )
            }
            // Maximum number of photos by place for the current account type
            "MAX_PHOTOS" -> {
                val limitResId = if (isTouristOffice)
                    R.integer.limit_tourist_max_photos_per_place
                else
                    R.integer.limit_user_max_photos_per_place
                val limit = context.resources.getInteger(limitResId)
                foundException =
                    MaxPhotoException(context.getString(R.string.exception_max_photo, limit))
            }
            // Maximum number of places by placelist for the current account type
            "MAX_PLACES_BY_PLACELIST" -> {
                val limitResId = if (isTouristOffice)
                    R.integer.limit_tourist_max_places_per_placelist
                else
                    R.integer.limit_user_max_places_per_placelist
                val limit = context.resources.getInteger(limitResId)
                foundException = MaxPlaceByPlacelistException(
                    context.getString(
                        R.string.exception_max_place_by_placelist,
                        limit
                    )
                )
            }
            // Default branch for errors without numeric parameters
            else -> {
                // Look up string resource and exception factory
                val (stringResId, exception) = errorMap[code] ?: Pair(
                    R.string.exception_unknown,
                    ::UnknownException
                )
                // Load localized message from resources
                val translatedMessage = context.getString(stringResId)
                // Instantiate mapped exception with translated message
                foundException = exception.invoke(translatedMessage)
            }
        }
        return foundException
    }

    /**
     * Static table that link API codes to string resources and exception types
     */
    companion object {
        private val errorMap = mapOf(
            "ALREADY_ASSOCIATED" to Pair(
                R.string.exception_already_associated,
                ::AlreadyAssociatedException
            ),
            "ALREADY_COMMENTED_PLACE" to Pair(
                R.string.exception_already_commented_place,
                ::AlreadyCommentedPlaceException
            ),
            "ALREADY_COMMENTED_PLACELIST" to Pair(
                R.string.exception_already_commented_placelist,
                ::AlreadyCommentedPlacelistException
            ),
            "ALREADY_EXIST_USER" to Pair(
                R.string.exception_already_exist_user,
                ::AlreadyExistUserException
            ),
            "FUNCTIONAL_ERROR" to Pair(R.string.exception_functional, ::FunctionalException),
            "INVALID_REQUEST" to Pair(
                R.string.exception_invalid_request,
                ::InvalidRequestException
            ),
            "INVALID_TOKEN" to Pair(R.string.exception_invalid_token, ::InvalidTokenException),
            "NOT_ASSOCIATED" to Pair(R.string.exception_not_associated, ::NotAssociatedException),
            "NOT_EXIST_COMMENT" to Pair(
                R.string.exception_not_exist_comment,
                ::NotExistCommentException
            ),
            "NOT_EXIST_PHOTO" to Pair(R.string.exception_not_exist_photo, ::NotExistPhotoException),
            "NOT_EXIST_PLACE" to Pair(R.string.exception_not_exist_place, ::NotExistPlaceException),
            "NOT_EXIST_PLACELIST" to Pair(
                R.string.exception_not_exist_placelist,
                ::NotExistPlacelistException
            ),
            "NOT_EXIST_USER" to Pair(R.string.exception_not_exist_user, ::NotExistUserException),
            "TECHNICAL_ERROR" to Pair(R.string.exception_technical, ::TechnicalException),
            "UNKNOWN_ERROR" to Pair(R.string.exception_unknown, ::UnknownException),
            "UNRECOGNISED_USER" to Pair(
                R.string.exception_unrecognized_user,
                ::UnrecognizedUserException
            )
        )
    }
}
