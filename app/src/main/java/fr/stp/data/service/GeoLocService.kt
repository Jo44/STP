package fr.stp.data.service

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.service.IGeoLocService
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

/**
 * Geolocation service implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GeoLocService(
    private val context: Context,
    private val userPreference: IUserPreference,
    private val logger: ILogger
) : IGeoLocService {
    private val tag = "GeoLoc_Service"

    // Location permissions requested by app
    private val geoLocPermissions = arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    )

    // ActivityResult API launcher for permission requests
    private var permissionLauncher: ActivityResultLauncher<Array<String>>? = null

    // Continuation resumed when permission dialog complete
    private var permissionContinuation: ((Boolean) -> Unit)? = null

    /**
     * Register permission launcher on host Activity
     *
     * @param activity ComponentActivity
     * @return Unit
     */
    override fun initPermission(activity: ComponentActivity) {
        logger.i(tag, "Initializing geolocation permission launcher")
        permissionLauncher = activity.registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            // Check whether at least one permission was granted
            val granted = permissions.entries.any { it.value }
            // Resume waiting coroutine when present
            permissionContinuation?.invoke(granted)
            permissionContinuation = null
        }
    }

    /**
     * Request coarse/fine geolocation permissions when needed
     *
     * @return Boolean
     */
    override suspend fun requestPermission(): Boolean {
        var requestGeoLocPermission = true
        // Request permissions only when not already granted
        if (!hasPermission()) {
            // Wait for user decision through ActivityResult API
            requestGeoLocPermission = suspendCancellableCoroutine { continuation ->
                // Store continuation to resume after dialog
                permissionContinuation = { granted ->
                    continuation.resume(granted)
                }
                // Clear continuation if coroutine is canceled
                continuation.invokeOnCancellation {
                    permissionContinuation = null
                }
                // Launch permission request when launcher exist
                if (permissionLauncher != null) {
                    // Start system permission dialog
                    logger.i(tag, "Requesting geolocation permission")
                    permissionLauncher?.launch(geoLocPermissions)
                } else {
                    // Fall back to legacy requestPermissions when launcher is missing
                    if (context is Activity) {
                        logger.i(
                            tag,
                            "Re-initializing geolocation permission flow via ActivityCompat"
                        )
                        // Request permissions directly when context is an Activity
                        ActivityCompat.requestPermissions(
                            context,
                            geoLocPermissions,
                            1001
                        )
                    } else {
                        logger.i(
                            tag,
                            "Invalid context for geolocation permission launcher initialization"
                        )
                        // Immediately fail when context is not an Activity
                        permissionContinuation?.invoke(false)
                        permissionContinuation = null
                    }
                }
            }
        }
        return requestGeoLocPermission
    }

    /**
     * Check geolocation permission (fine / coarse)
     *
     * @return Boolean
     */
    override fun hasPermission(): Boolean {
        // Check fine geolocation permission
        val hasFineLocationPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        logger.i(tag, "Fine geolocation permission granted : $hasFineLocationPermission")
        // Check coarse geolocation permission
        val hasCoarseLocationPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        logger.i(tag, "Coarse geolocation permission granted : $hasCoarseLocationPermission")
        // Return true when either permission is granted
        return hasFineLocationPermission || hasCoarseLocationPermission
    }

    /**
     * Persist last user choice about geolocation permission
     *
     * @param granted Boolean
     * @return Unit
     */
    override suspend fun savePermission(granted: Boolean) {
        userPreference.setGeoLocPermission(granted)
        logger.i(tag, "Geolocation permission saved : $granted")
    }
}
