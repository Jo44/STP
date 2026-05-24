package fr.stp.presentation.core.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.WindowCompat
import fr.stp.domain.platform.IGeoLocPermission
import fr.stp.domain.platform.IGoogleAuthGateway
import fr.stp.presentation.core.RootContainer
import org.koin.android.ext.android.inject

/**
 * Main Activity
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class MainActivity : ComponentActivity() {

    // Geolocation permission
    private val geoLocPermission: IGeoLocPermission by inject()

    // Google authentication gateway
    private val googleAuthGateway: IGoogleAuthGateway by inject()

    // Google authentication launcher
    private lateinit var googleAuthLauncher: ActivityResultLauncher<IntentSenderRequest>

    // Google authentication callback
    private var googleAuthCallback: ((Intent?) -> Unit)? = null

    /**
     * On Create
     *
     * @param savedInstanceState Bundle?
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable drawing behind system bars
        WindowCompat.setDecorFitsSystemWindows(window, false)
        // Register geolocation permission
        geoLocPermission.bindHost(this)
        // Initialize goelocation permission launcher
        geoLocPermission.initializeLauncher()
        // Register Google authentication gateway
        googleAuthGateway.bindHost(this)
        // Register Google authentication launcher
        googleAuthLauncher = registerGoogleAuthLauncher()
        // Content
        setContent {
            // Root container
            RootContainer(
                googleAuthLauncher = { intentSender, callback ->
                    googleAuthCallback = callback
                    intentSender?.let { sender ->
                        val intentSenderRequest = IntentSenderRequest.Builder(sender).build()
                        googleAuthLauncher.launch(intentSenderRequest)
                    } ?: callback(null)
                }
            )
        }
    }

    /**
     * On Resume
     */
    override fun onResume() {
        super.onResume()
        // Rebind geolocation permission
        geoLocPermission.bindHost(this)
        // Rebind Google authentication gateway
        googleAuthGateway.bindHost(this)
    }

    /**
     * Register Google authentication launcher
     *
     * @return ActivityResultLauncher<IntentSenderRequest>
     */
    private fun registerGoogleAuthLauncher(): ActivityResultLauncher<IntentSenderRequest> {
        return registerForActivityResult(
            ActivityResultContracts.StartIntentSenderForResult()
        ) { result ->
            val resultCode = result.resultCode
            val data = result.data
            googleAuthCallback?.invoke(
                if (resultCode == RESULT_OK) data else null
            )
            googleAuthCallback = null
        }
    }
}
