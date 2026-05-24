package fr.stp.domain.usecase.geoloc

import fr.stp.domain.platform.ILogger
import fr.stp.domain.service.IGeoLocService

/**
 * Check geolocation permission use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CheckGeoLocPermissionUC(
    private val geoLocService: IGeoLocService,
    private val logger: ILogger
) {
    private val tag = "Check_GeoLoc_Permission_UC"

    /**
     * Check geoloc permission
     */
    suspend operator fun invoke() {
        logger.i(tag, "Check geolocation permission")
        var hasPermission = geoLocService.hasPermission()
        logger.i(tag, "Geolocation permission readed : $hasPermission")
        if (!hasPermission) {
            hasPermission = geoLocService.requestPermission()
            logger.i(tag, "Geolocation permission requested : $hasPermission")
        }
        geoLocService.savePermission(hasPermission)
        logger.i(tag, "Geolocation permission saved")
    }
}
