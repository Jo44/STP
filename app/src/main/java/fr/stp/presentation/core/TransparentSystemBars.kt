package fr.stp.presentation.core

import android.graphics.Color
import android.view.WindowInsets
import android.view.WindowInsetsController
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView

/**
 * Transparent system bars
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun TransparentSystemBars() {
    val view = LocalView.current
    if (!view.isInEditMode) {
        val context = view.context
        if (context is ComponentActivity) {
            DisposableEffect(context) {
                // Enable edge-to-edge
                context.enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                    navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
                )
                // Hide navigation bars and show them on swipe
                context.window.insetsController?.let { insetsController ->
                    insetsController.systemBarsBehavior =
                        WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                    insetsController.hide(WindowInsets.Type.navigationBars())
                }
                onDispose { }
            }
        }
    }
}
