package fr.stp.domain.service

import androidx.activity.ComponentActivity

/**
 * Geolocation service interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IGeoLocService {
    /**
     * Register permission launcher on host Activity
     *
     * @param activity ComponentActivity
     * @return Unit
     */
    fun initPermission(activity: ComponentActivity)

    /**
     * Request coarse/fine geolocation permissions when needed
     *
     * @return Boolean
     */
    suspend fun requestPermission(): Boolean

    /**
     * Check geolocation permission (fine / coarse)
     *
     * @return Boolean
     */
    fun hasPermission(): Boolean

    /**
     * Persist last user choice about geolocation permission
     *
     * @param granted Boolean
     * @return Unit
     */
    suspend fun savePermission(granted: Boolean)
}
