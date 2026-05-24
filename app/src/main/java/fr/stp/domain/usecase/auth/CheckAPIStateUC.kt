package fr.stp.domain.usecase.auth

import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IAuthRepository

/**
 * Check API state use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CheckAPIStateUC(
    private val authRepository: IAuthRepository,
    private val logger: ILogger
) {
    private val tag = "Check_API_State_UC"

    /**
     * Check API state
     *
     * @return Boolean
     */
    suspend operator fun invoke(): Boolean {
        logger.i(tag, "Checking API state")
        val available = try {
            val online = authRepository.getState()?.online ?: false
            online
        } catch (ex: Exception) {
            logger.e(tag, "Error while checking API state", ex)
            false
        }
        if (available) logger.i(tag, "API state : online")
        else logger.i(tag, "API state : offline")
        return available
    }
}
