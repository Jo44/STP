package fr.stp.data.datasource.impl

import fr.stp.data.datasource.inter.IAuthDatasource
import fr.stp.data.model.dto.auth.APIStateDTO
import fr.stp.data.model.dto.auth.LogInDTO
import fr.stp.data.model.dto.auth.SignUpDTO
import fr.stp.data.model.dto.auth.TokenDTO
import fr.stp.data.model.dto.auth.UserDTO
import fr.stp.data.service.IAPIEndpoints
import fr.stp.data.service.IAPIService

/**
 * Authentication datasource implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AuthDatasource(
    private val endpoint: IAPIEndpoints,
    private val service: IAPIService
) : IAuthDatasource {
    /**
     * Get API state
     *
     * @return APIStateDTO?
     */
    override suspend fun getState(): APIStateDTO? =
        service.call { endpoint.getState() }

    /**
     * User signup
     *
     * @param name String
     * @param email String
     * @param password String
     * @return UserDTO?
     */
    override suspend fun signup(name: String, email: String, password: String): UserDTO? =
        service.call { endpoint.signup(SignUpDTO(name, email, password)) }

    /**
     * User login
     *
     * @param email String?
     * @param password String?
     * @param googleToken String?
     * @return UserDTO?
     */
    override suspend fun login(
        email: String?,
        password: String?,
        googleToken: String?
    ): UserDTO? =
        service.call { endpoint.login(LogInDTO(email, password, googleToken)) }

    /**
     * Refresh STPT
     *
     * @param refreshToken String
     * @return TokenDTO?
     */
    override suspend fun refreshSTPT(refreshToken: String): TokenDTO? =
        service.call { endpoint.refreshSTPT(TokenDTO(refreshToken)) }

    /**
     * Refresh JWT
     *
     * @param stpt String
     * @return TokenDTO?
     */
    override suspend fun refreshJWT(stpt: String): TokenDTO? =
        service.call { endpoint.refreshJWT(TokenDTO(stpt)) }

    /**
     * User logout
     *
     * @param refreshToken String
     * @return UserDTO?
     */
    override suspend fun logout(refreshToken: String): UserDTO? =
        service.call { endpoint.logout(TokenDTO(refreshToken)) }
}
