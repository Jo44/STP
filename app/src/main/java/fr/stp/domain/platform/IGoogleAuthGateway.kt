package fr.stp.domain.platform

/**
 * Google authentication gateway interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IGoogleAuthGateway {
    /**
     * Bind host activity to gateway
     *
     * @param host Any
     * @return Unit
     */
    fun bindHost(host: Any)

    /**
     * Start Google sign-in process
     *
     * @return Boolean
     */
    suspend fun startSignIn(): Boolean

    /**
     * Get Google ID token after successful sign-in
     *
     * @return String?
     */
    suspend fun getIdToken(): String?

    /**
     * Check if user canceled last sign-in attempt
     *
     * @return Boolean
     */
    fun wasUserCanceled(): Boolean

    /**
     * Return failure reason for last sign-in attempt
     *
     * @return String
     */
    fun getLastFailureReason(): String
}
