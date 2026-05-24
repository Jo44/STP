package fr.stp.domain.usecase.auth

import fr.stp.domain.exception.UnknownException
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.repository.IAuthRepository
import fr.stp.domain.service.GlobalTools

/**
 * Sign up use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class SignUpUC(
    private val authRepository: IAuthRepository,
    private val stringProvider: IStringProvider,
    private val userPreference: IUserPreference,
    private val logger: ILogger
) {
    private val tag = "Sign_Up_UC"

    /**
     * Sign up
     *
     * @param name String
     * @param email String
     * @param password String
     */
    suspend operator fun invoke(name: String, email: String, password: String) {
        logger.i(tag, "Sign up")
        try {
            val encodedPassword = GlobalTools.encode(password)
            val user = authRepository.signup(name, email, encodedPassword!!)
                ?: throw UnknownException(stringProvider.unknownError())
            logger.i(tag, "User [${user.name}] registered")
            userPreference.persistUser(user)
        } catch (ex: Exception) {
            logger.e(tag, "User registration failed", ex)
        }
    }
}
