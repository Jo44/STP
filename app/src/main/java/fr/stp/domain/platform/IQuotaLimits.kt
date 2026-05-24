package fr.stp.domain.platform

/**
 * Quota limits interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IQuotaLimits {
    /**
     * Get max places quota
     *
     * @return Int
     */
    suspend fun maxPlaces(): Int

    /**
     * Get max comments by place quota
     *
     * @return Int
     */
    suspend fun maxCommentsByPlace(): Int

    /**
     * Get max photos by place quota
     *
     * @return Int
     */
    suspend fun maxPhotosByPlace(): Int

    /**
     * Get max placelists quota
     *
     * @return Int
     */
    suspend fun maxPlacelists(): Int

    /**
     * Get max comments by placelist quota
     *
     * @return Int
     */
    suspend fun maxCommentsByPlacelist(): Int

    /**
     * Get max places by placelist quota
     *
     * @return Int
     */
    suspend fun maxPlacesByPlacelist(): Int
}
