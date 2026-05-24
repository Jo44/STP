package fr.stp.domain.platform

/**
 * User preference interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IUserPreference {
    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                       CLEAR                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Delete stored data (Name / Email / Role / Refresh Token / STPT / JWT)
     *
     * @return Unit
     */
    suspend fun clearDatas()

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                         JWT                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve JWT
     *
     * @return String?
     */
    suspend fun getJWT(): String?

    /**
     * Save JWT
     *
     * @param jwt String?
     * @return Unit
     */
    suspend fun setJWT(jwt: String?)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                        STPT                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve STPT
     *
     * @return String?
     */
    suspend fun getSTPT(): String?

    /**
     * Save STPT
     *
     * @param stpt String?
     * @return Unit
     */
    suspend fun setSTPT(stpt: String?)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                   REFRESH TOKEN                                      /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve refresh token
     *
     * @return String?
     */
    suspend fun getRefreshToken(): String?

    /**
     * Save refresh token
     *
     * @param refreshToken String?
     * @return Unit
     */
    suspend fun setRefreshToken(refreshToken: String?)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                            GEOLOCATION PERMISSION                                    /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve geolocation permission
     *
     * @return Boolean
     */
    suspend fun getGeoLocPermission(): Boolean

    /**
     * Save geolocation permission
     *
     * @param hasPermission Boolean
     * @return Unit
     */
    suspend fun setGeoLocPermission(hasPermission: Boolean)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                       NAME                                           /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve name
     *
     * @return String
     */
    suspend fun getName(): String

    /**
     * Save name
     *
     * @param name String?
     * @return Unit
     */
    suspend fun setName(name: String?)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                       EMAIL                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve email
     *
     * @return String
     */
    suspend fun getEmail(): String

    /**
     * Save email
     *
     * @param email String?
     * @return Unit
     */
    suspend fun setEmail(email: String?)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                        ROLE                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve user's role
     *
     * @return Boolean
     */
    suspend fun isTouristOffice(): Boolean

    /**
     * Save user's role
     *
     * @param isTouristOffice Boolean
     * @return Unit
     */
    suspend fun setRole(isTouristOffice: Boolean)
}
