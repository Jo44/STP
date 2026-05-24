package fr.stp.domain.usecase.auth

import fr.stp.domain.exception.UnknownException
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.repository.IAuthRepository

/**
 * Google log in use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GoogleLogInUC(
    private val authRepository: IAuthRepository,
    private val stringProvider: IStringProvider,
    private val userPreference: IUserPreference,
    private val logger: ILogger
) {
    private val tag = "Google_Log_In_UC"

    /**
     * Google log in
     *
     * @param googleToken String
     */
    suspend operator fun invoke(googleToken: String) {
        logger.i(tag, "Log in (via Google OAuth)")
        try {
            val user = authRepository.login(null, null, googleToken)
                ?: throw UnknownException(stringProvider.unknownError())
            logger.i(tag, "User [${user.name}] authenticated (via Google OAuth)")
            userPreference.persistUser(user)
        } catch (ex: Exception) {
            logger.e(tag, "User authentication (via Google OAuth) failed", ex)
        }
    }
}
