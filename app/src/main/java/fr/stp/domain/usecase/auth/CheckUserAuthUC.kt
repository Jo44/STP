package fr.stp.domain.usecase.auth

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IUserPreference

/**
 * Check user authentication use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CheckUserAuthUC(
    private val userPreference: IUserPreference,
    private val logger: ILogger
) {
    private val tag = "Check_User_Auth_UC"

    /**
     * Check user authentication
     *
     * @return Boolean
     */
    suspend operator fun invoke(): Boolean {
        logger.i(tag, "Check user authentication")
        val authenticated = try {
            val refreshToken = userPreference.getRefreshToken()
            !refreshToken.isNullOrEmpty()
        } catch (ex: Exception) {
            logger.e(tag, "Error while checking user authentication", ex)
            false
        }
        if (authenticated) logger.i(tag, "User authenticated")
        else logger.i(tag, "User unauthenticated")
        return authenticated
    }
}
