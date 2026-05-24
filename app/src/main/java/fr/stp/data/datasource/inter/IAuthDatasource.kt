package fr.stp.data.datasource.inter

import fr.stp.data.model.dto.auth.APIStateDTO
import fr.stp.data.model.dto.auth.TokenDTO
import fr.stp.data.model.dto.auth.UserDTO

/**
 * Authentication datasource interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IAuthDatasource {
    /**
     * Get API state
     *
     * @return APIStateDTO?
     */
    suspend fun getState(): APIStateDTO?

    /**
     * User signp
     *
     * @param name String
     * @param email String
     * @param password String
     * @return UserDTO?
     */
    suspend fun signup(name: String, email: String, password: String): UserDTO?

    /**
     * User login
     *
     * @param email String?
     * @param password String?
     * @param googleToken String?
     * @return UserDTO?
     */
    suspend fun login(email: String?, password: String?, googleToken: String?): UserDTO?

    /**
     * Refresh STPT
     *
     * @param refreshToken String
     * @return TokenDTO?
     */
    suspend fun refreshSTPT(refreshToken: String): TokenDTO?

    /**
     * Refresh JWT
     *
     * @param stpt String
     * @return TokenDTO?
     */
    suspend fun refreshJWT(stpt: String): TokenDTO?

    /**
     * User logout
     *
     * @param refreshToken String
     * @return UserDTO?
     */
    suspend fun logout(refreshToken: String): UserDTO?
}
