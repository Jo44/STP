package fr.stp.presentation.feature.auth

import android.content.Intent
import android.content.IntentSender
import androidx.compose.runtime.compositionLocalOf

/**
 * Google authentication launcher
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */

/**
 * Start Google authentication flow and deliver resulting intent callback
 */
typealias LaunchGoogleAuth = (IntentSender?, (Intent?) -> Unit) -> Unit

/**
 * Composition local of Google authentication launcher
 */
val LocalGoogleAuthLauncher = compositionLocalOf<LaunchGoogleAuth> {
    { _, _ -> error("Google authentication launcher not initialized") }
}
