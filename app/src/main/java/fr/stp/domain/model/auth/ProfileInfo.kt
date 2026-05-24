package fr.stp.domain.model.auth

/**
 * Profile information model
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class ProfileInfo(
    val name: String,
    val email: String,
    val isTouristOffice: Boolean
)
