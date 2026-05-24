package fr.stp.domain.usecase.auth

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.repository.IAuthRepository

/**
 * Log out use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class LogOutUC(
    private val authRepository: IAuthRepository,
    private val userPreference: IUserPreference,
    private val logger: ILogger
) {
    private val tag = "Log_Out_UC"

    /**
     * Log out
     */
    suspend operator fun invoke() {
        logger.i(tag, "Log out")
        // Try to notify the API
        val refreshToken = userPreference.getRefreshToken()
        if (!refreshToken.isNullOrBlank()) {
            try {
                authRepository.logout(refreshToken)
            } catch (ex: Exception) {
                logger.e(tag, "Error while notifying API of logout", ex)
            }
        }
        // Always clear local data
        logger.i(tag, "User [${userPreference.getName()}] logged out")
        userPreference.clearDatas()
    }
}
