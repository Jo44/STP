package fr.stp.domain.repository

import fr.stp.domain.model.auth.APIState
import fr.stp.domain.model.auth.Token
import fr.stp.domain.model.auth.User

/**
 * Authentication repository interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IAuthRepository {
    /**
     * Get API state
     *
     * @return APIState?
     */
    suspend fun getState(): APIState?

    /**
     * User signup
     *
     * @param name String
     * @param email String
     * @param password String
     * @return User?
     */
    suspend fun signup(name: String, email: String, password: String): User?

    /**
     * User login
     *
     * @param email String?
     * @param password String?
     * @param googleToken String?
     * @return User?
     */
    suspend fun login(
        email: String?,
        password: String?,
        googleToken: String?
    ): User?

    /**
     * Refresh STPT
     *
     * @param refreshToken String
     * @return Token?
     */
    suspend fun refreshSTPT(refreshToken: String): Token?

    /**
     * Refresh JWT
     *
     * @param stpt String
     * @return Token?
     */
    suspend fun refreshJWT(stpt: String): Token?

    /**
     * User logout
     *
     * @param refreshToken String
     * @return User?
     */
    suspend fun logout(refreshToken: String): User?
}
