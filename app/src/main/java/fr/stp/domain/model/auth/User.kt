package fr.stp.domain.model.auth

/**
 * User model
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class User(
    val name: String,
    val email: String,
    val isTouristOffice: Boolean,
    val refreshToken: String,
    val stpt: String,
    val jwt: String
)
