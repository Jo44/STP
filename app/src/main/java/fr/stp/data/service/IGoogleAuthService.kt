package fr.stp.data.service

import android.app.Activity

/**
 * Google authentication service interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IGoogleAuthService {
    /**
     * Set Activity used to present Google sign-in UI
     *
     * @param activity Activity
     * @return Unit
     */
    fun setActivity(activity: Activity)

    /**
     * Start Google sign-in flow
     *
     * @return Boolean
     */
    suspend fun initSignIn(): Boolean

    /**
     * Extract Google ID token string after successful sign-in
     *
     * @return String?
     */
    suspend fun getGoogleIdToken(): String?

    /**
     * Return true when user canceled last authentication attempt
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
