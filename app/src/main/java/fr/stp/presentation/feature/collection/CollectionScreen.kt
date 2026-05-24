package fr.stp.presentation.feature.collection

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
 * Collection screen
 *
 * @param onNavigateToLogIn () -> Unit
 * @param viewModel CollectionViewModel
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CollectionScreen(
    onNavigateToLogIn: () -> Unit,
    viewModel: CollectionViewModel = koinViewModel()
) {
    // Background state
    val backgroundState = LocalBackgroundState.current
    LaunchedEffect(Unit) {
        backgroundState.isBlur = false
    }
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Coroutine scope
    val coroutineScope = rememberCoroutineScope()
    // UI state
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState) {
        when (uiState) {
            // Clear success message
            is CollectionState.Success -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Clear error message
            is CollectionState.Error -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Navigate to Log In
            is CollectionState.NavigateToLogIn -> {
                onNavigateToLogIn()
                viewModel.resetState()
            }
            // Other cases
            else -> Unit
        }
    }
    // Render view
    CollectionView(
        isLandscape = isLandscape,
        uiState = uiState
    )
}

/**
 * Collection view
 *
 * @param isLandscape Boolean
 * @param uiState CollectionState
 */
@Composable
fun CollectionView(
    isLandscape: Boolean,
    uiState: CollectionState
) {
    // Box
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // TODO
        // Content
        Text(
            text = "Collection Screen",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineMedium
        )
        // Success message
        if (uiState is CollectionState.Success) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 50.dp else 0.dp)
            )
        }
        // Error message
        if (uiState is CollectionState.Error) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 50.dp else 0.dp)
            )
        }
        // Loading indicator
        if (uiState is CollectionState.Loading) {
            CustomLoading(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 100.dp else 50.dp)
                    .size(50.dp)
            )
        }
    }
}
