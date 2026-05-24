package fr.stp.presentation.feature.aroundme

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.stp.presentation.component.base.CustomLoading
import fr.stp.presentation.component.base.CustomToast
import fr.stp.presentation.core.LocalBackgroundState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

/**
 * Around Me screen
 *
 * @param onNavigateToLogIn () -> Unit
 * @param viewModel AroundMeViewModel
 * @param showWelcome Boolean
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun AroundMeScreen(
    onNavigateToLogIn: () -> Unit,
    viewModel: AroundMeViewModel = koinViewModel(),
    showWelcome: Boolean = false
) {
    // Background state
    val backgroundState = LocalBackgroundState.current
    LaunchedEffect(Unit) {
        backgroundState.isBlur = false
    }
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Authentication success message
    LaunchedEffect(Unit) {
        if (showWelcome) {
            delay(500)
            viewModel.onAuthSuccess()
        }
    }
    // Coroutine scope
    val coroutineScope = rememberCoroutineScope()
    // UI state
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState) {
        // Clear message / error
        if (uiState.message != null || uiState.error != null) {
            coroutineScope.launch {
                delay(2000)
                viewModel.resetState()
            }
        }
        // Navigate to Log In
        if (uiState.navigateToLogIn) {
            onNavigateToLogIn()
            viewModel.resetState()
        }
    }
    // Render view
    AroundMeView(
        isLandscape = isLandscape,
        uiState = uiState
    )
}

/**
 * Around Me view
 *
 * @param isLandscape Boolean
 * @param uiState AroundMeState
 */
@Composable
fun AroundMeView(
    isLandscape: Boolean,
    uiState: AroundMeState
) {
    // Box
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // TODO: Map implementation
        // Content
        Text(
            text = "Around Me Screen",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineMedium
        )
        // Toast message
        val toastMessage = uiState.message ?: uiState.error
        if (toastMessage != null) {
            CustomToast(
                message = toastMessage,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 50.dp else 0.dp)
            )
        }
        // Loading indicator
        if (uiState.isLoadingMap) {
            CustomLoading(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 100.dp else 50.dp)
                    .size(50.dp)
            )
        }
    }
}
