package fr.stp.data.platform

import android.app.Activity
import fr.stp.data.service.IGoogleAuthService
import fr.stp.domain.platform.IGoogleAuthGateway

/**
 * Google authentication gateway implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GoogleAuthGateway(
    private val googleAuthService: IGoogleAuthService
) : IGoogleAuthGateway {
    private var activity: Activity? = null

    /**
     * Bind host activity to gateway
     *
     * @param host Any
     * @return Unit
     */
    override fun bindHost(host: Any) {
        if (host is Activity) {
            this.activity = host
        }
    }

    /**
     * Start Google sign-in process
     *
     * @return Boolean
     */
    override suspend fun startSignIn(): Boolean {
        activity?.let { googleAuthService.setActivity(it) }
        return googleAuthService.initSignIn()
    }

    /**
     * Get Google ID token after successful sign-in
     *
     * @return String?
     */
    override suspend fun getIdToken(): String? = googleAuthService.getGoogleIdToken()

    /**
     * Check if user canceled last sign-in attempt
     *
     * @return Boolean
     */
    override fun wasUserCanceled(): Boolean = googleAuthService.wasUserCanceled()

    /**
     * Return failure reason for last sign-in attempt
     *
     * @return String
     */
    override fun getLastFailureReason(): String = googleAuthService.getLastFailureReason()
}
