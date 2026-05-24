package fr.stp.domain.platform

/**
 * Geolocation permission interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IGeoLocPermission {
    /**
     * Bind host activity to permission handler
     *
     * @param host Any
     * @return Unit
     */
    fun bindHost(host: Any)

    /**
     * Initialize permission launcher on bound host activity
     *
     * @return Unit
     */
    fun initializeLauncher()
}
