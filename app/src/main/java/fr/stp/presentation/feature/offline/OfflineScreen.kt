package fr.stp.presentation.feature.offline

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.stp.R
import fr.stp.presentation.component.base.CustomButton
import fr.stp.presentation.component.base.CustomCard
import fr.stp.presentation.component.base.CustomLoading
import fr.stp.presentation.component.base.CustomToast
import fr.stp.presentation.core.LocalBackgroundState
import fr.stp.presentation.style.ColorStyle
import fr.stp.presentation.style.Transparent
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

/**
 * Offline screen
 *
 * @param onNavigateToSplash () -> Unit
 * @param viewModel OfflineViewModel
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun OfflineScreen(
    onNavigateToSplash: () -> Unit,
    viewModel: OfflineViewModel = koinViewModel()
) {
    // Background state
    val backgroundState = LocalBackgroundState.current
    LaunchedEffect(Unit) {
        backgroundState.isBlur = true
    }
    // Coroutine scope
    val coroutineScope = rememberCoroutineScope()
    // UI state
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState) {
        when (uiState) {
            // Clear error message
            is OfflineState.Error -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Navigate to Splash
            is OfflineState.NavigateToSplash -> {
                onNavigateToSplash()
                viewModel.resetState()
            }
            // Other cases
            else -> Unit
        }
    }
    // Render view
    OfflineView(
        uiState = uiState,
        onCloseClick = viewModel::onCloseClick,
        onRetryClick = viewModel::onRetryClick
    )
}

/**
 * Offline view
 *
 * @param uiState OfflineState
 * @param onCloseClick () -> Unit
 * @param onRetryClick () -> Unit
 */
@Composable
fun OfflineView(
    uiState: OfflineState,
    onCloseClick: () -> Unit,
    onRetryClick: () -> Unit
) {
    // Box
    Box(modifier = Modifier.fillMaxSize()) {
        // Card
        CustomCard(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp, 16.dp),
            border = BorderStroke(0.dp, Transparent)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Offline image
                Image(
                    painter = painterResource(id = R.drawable.offline),
                    contentDescription = stringResource(id = R.string.offline_img),
                    modifier = Modifier.size(120.dp)
                )
                Spacer(modifier = Modifier.size(16.dp))
                // Message
                Text(
                    text = stringResource(id = R.string.offline_message),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ColorStyle.primary,
                    textAlign = TextAlign.Center
                )
            }
        }
        // Bottom Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp)
                .align(Alignment.BottomCenter),
            horizontalArrangement = Arrangement.Center
        ) {
            // Fixed-width buttons
            Box(
                modifier = Modifier.width(332.dp),
                contentAlignment = Alignment.Center
            ) {
                Row {
                    // Close button
                    CustomButton(
                        text = stringResource(id = R.string.offline_close),
                        onClick = onCloseClick,
                        enabled = uiState !is OfflineState.Loading,
                        modifier = Modifier.width(150.dp)
                    )
                    Spacer(modifier = Modifier.width(32.dp))
                    // Retry button
                    CustomButton(
                        text = stringResource(id = R.string.offline_retry),
                        onClick = onRetryClick,
                        enabled = uiState !is OfflineState.Loading,
                        modifier = Modifier.width(150.dp)
                    )
                }
            }
        }
        // Error message
        if (uiState is OfflineState.Error) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 64.dp)
            )
        }
        // Loading indicator
        if (uiState is OfflineState.Loading) {
            CustomLoading(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 114.dp)
                    .size(50.dp)
            )
        }
    }
}
