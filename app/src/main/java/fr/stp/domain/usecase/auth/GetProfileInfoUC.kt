package fr.stp.domain.usecase.auth

import fr.stp.domain.model.auth.ProfileInfo
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IUserPreference

/**
 * Get profile information use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GetProfileInfoUC(
    private val userPreference: IUserPreference,
    private val logger: ILogger
) {
    private val tag = "Get_Profile_Info_UC"

    /**
     * Get profile information
     *
     * @return ProfileInfo
     */
    suspend operator fun invoke(): ProfileInfo {
        val info = ProfileInfo(
            name = userPreference.getName(),
            email = userPreference.getEmail(),
            isTouristOffice = userPreference.isTouristOffice()
        )
        logger.i(tag, "Retrieved profile information for ${info.name}")
        return info
    }
}
