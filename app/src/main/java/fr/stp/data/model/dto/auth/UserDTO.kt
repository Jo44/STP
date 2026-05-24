package fr.stp.data.model.dto.auth

/**
 * User DTO
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class UserDTO(
    val name: String,
    val email: String,
    val tourist: Boolean,
    val refreshToken: String,
    val stpt: String,
    val jwt: String
)
