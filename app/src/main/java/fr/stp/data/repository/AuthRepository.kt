package fr.stp.data.repository

import fr.stp.data.datasource.inter.IAuthDatasource
import fr.stp.data.mapper.toAPIState
import fr.stp.data.mapper.toToken
import fr.stp.data.mapper.toUser
import fr.stp.domain.model.auth.APIState
import fr.stp.domain.model.auth.Token
import fr.stp.domain.model.auth.User
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IAuthRepository

/**
 * Authentication repository implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AuthRepository(
    private val authDataSource: IAuthDatasource,
    private val logger: ILogger
) : IAuthRepository {
    private val tag = "Auth_Repository"

    /**
     * Get API state
     *
     * @return APIState?
     */
    override suspend fun getState(): APIState? {
        logger.i(tag, "Retrieving API state")
        return authDataSource.getState()?.toAPIState()
    }

    /**
     * User signup
     *
     * @param name String
     * @param email String
     * @param password String
     * @return User?
     */
    override suspend fun signup(
        name: String,
        email: String,
        password: String
    ): User? {
        logger.i(tag, "Signing up user")
        return authDataSource.signup(name, email, password)?.toUser()
    }

    /**
     * User login
     *
     * @param email String?
     * @param password String?
     * @param googleToken String?
     * @return User?
     */
    override suspend fun login(
        email: String?,
        password: String?,
        googleToken: String?
    ): User? {
        logger.i(tag, "Logging in user")
        return authDataSource.login(email, password, googleToken)?.toUser()
    }

    /**
     * Refresh STPT
     *
     * @param refreshToken String
     * @return Token?
     */
    override suspend fun refreshSTPT(refreshToken: String): Token? {
        logger.i(tag, "Refreshing STPT")
        return authDataSource.refreshSTPT(refreshToken)?.toToken()
    }

    /**
     * Refresh JWT
     *
     * @param stpt String
     * @return Token?
     */
    override suspend fun refreshJWT(stpt: String): Token? {
        logger.i(tag, "Refreshing JWT")
        return authDataSource.refreshJWT(stpt)?.toToken()
    }

    /**
     * User logout
     *
     * @param refreshToken String
     * @return User?
     */
    override suspend fun logout(refreshToken: String): User? {
        logger.i(tag, "Logging out user")
        return authDataSource.logout(refreshToken)?.toUser()
    }
}
