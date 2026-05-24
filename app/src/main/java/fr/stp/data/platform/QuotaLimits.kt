package fr.stp.data.platform

import android.content.Context
import fr.stp.R
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.platform.IUserPreference

/**
 * Quota limits implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class QuotaLimits(
    private val context: Context,
    private val userPreference: IUserPreference
) : IQuotaLimits {
    /**
     * Get max places quota
     *
     * @return Int
     */
    override suspend fun maxPlaces(): Int {
        val resId = if (userPreference.isTouristOffice()) {
            R.integer.limit_tourist_max_places
        } else {
            R.integer.limit_user_max_places
        }
        return context.resources.getInteger(resId)
    }

    /**
     * Get max comments by place quota
     *
     * @return Int
     */
    override suspend fun maxCommentsByPlace(): Int {
        return 1
    }

    /**
     * Get max photos by place quota
     *
     * @return Int
     */
    override suspend fun maxPhotosByPlace(): Int {
        val resId = if (userPreference.isTouristOffice()) {
            R.integer.limit_tourist_max_photos_per_place
        } else {
            R.integer.limit_user_max_photos_per_place
        }
        return context.resources.getInteger(resId)
    }

    /**
     * Get max placelists quota
     *
     * @return Int
     */
    override suspend fun maxPlacelists(): Int {
        val resId = if (userPreference.isTouristOffice()) {
            R.integer.limit_tourist_max_placelists
        } else {
            R.integer.limit_user_max_placelists
        }
        return context.resources.getInteger(resId)
    }

    /**
     * Get max comments by placelist quota
     *
     * @return Int
     */
    override suspend fun maxCommentsByPlacelist(): Int {
        return 1
    }

    /**
     * Get max places by placelist quota
     *
     * @return Int
     */
    override suspend fun maxPlacesByPlacelist(): Int {
        val resId = if (userPreference.isTouristOffice()) {
            R.integer.limit_tourist_max_places_per_placelist
        } else {
            R.integer.limit_user_max_places_per_placelist
        }
        return context.resources.getInteger(resId)
    }
}
