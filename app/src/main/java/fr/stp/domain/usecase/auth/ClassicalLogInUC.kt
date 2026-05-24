package fr.stp.domain.usecase.auth

import fr.stp.domain.exception.UnknownException
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.repository.IAuthRepository
import fr.stp.domain.service.GlobalTools

/**
 * Classical log in use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class ClassicalLogInUC(
    private val authRepository: IAuthRepository,
    private val stringProvider: IStringProvider,
    private val userPreference: IUserPreference,
    private val logger: ILogger
) {
    private val tag = "Classical_Log_In_UC"

    /**
     * Classical log in
     *
     * @param email String
     * @param password String
     */
    suspend operator fun invoke(email: String, password: String) {
        logger.i(tag, "Log in (via password)")
        try {
            val encodedPassword = GlobalTools.encode(password)
            val user = authRepository.login(email, encodedPassword, null)
                ?: throw UnknownException(stringProvider.unknownError())
            logger.i(tag, "User [${user.name}] authenticated (via password)")
            userPreference.persistUser(user)
        } catch (ex: Exception) {
            logger.e(tag, "User authentication (via password) failed", ex)
        }
    }
}
