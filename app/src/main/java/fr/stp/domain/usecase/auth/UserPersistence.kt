package fr.stp.domain.usecase.auth

import fr.stp.domain.model.auth.User
import fr.stp.domain.platform.IUserPreference

/**
 * User persistence
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */

/**
 * Persist user fields to preferences
 *
 * @param user User
 * @return Unit
 */
internal suspend fun IUserPreference.persistUser(user: User) {
    setName(user.name)
    setEmail(user.email)
    setRole(user.isTouristOffice)
    setRefreshToken(user.refreshToken)
    setSTPT(user.stpt)
    setJWT(user.jwt)
}
