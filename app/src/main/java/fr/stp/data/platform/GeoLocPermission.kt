package fr.stp.data.platform

import androidx.activity.ComponentActivity
import fr.stp.domain.platform.IGeoLocPermission
import fr.stp.domain.service.IGeoLocService

/**
 * Geolocation permission implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GeoLocPermission(
    private val geoLocService: IGeoLocService
) : IGeoLocPermission {
    private var activity: ComponentActivity? = null

    /**
     * Bind host activity to permission handler
     *
     * @param host Any
     * @return Unit
     */
    override fun bindHost(host: Any) {
        if (host is ComponentActivity) {
            this.activity = host
        }
    }

    /**
     * Initialize permission launcher on bound host activity
     *
     * @return Unit
     */
    override fun initializeLauncher() {
        activity?.let { geoLocService.initPermission(it) }
    }
}
