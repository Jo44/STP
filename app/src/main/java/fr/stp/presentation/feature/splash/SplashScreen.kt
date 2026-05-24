package fr.stp.presentation.feature.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.stp.R
import fr.stp.presentation.component.base.CustomCard
import fr.stp.presentation.component.base.CustomLoading
import fr.stp.presentation.core.LocalBackgroundState
import fr.stp.presentation.style.Transparent
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import kotlin.math.roundToInt

/**
 * Splash screen
 *
 * @param onNavigateToAroundMe () -> Unit
 * @param onNavigateToLogIn () -> Unit
 * @param onNavigateToOffline () -> Unit
 * @param viewModel SplashViewModel
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun SplashScreen(
    onNavigateToAroundMe: () -> Unit,
    onNavigateToLogIn: () -> Unit,
    onNavigateToOffline: () -> Unit,
    viewModel: SplashViewModel = koinViewModel()
) {
    // Background state
    val backgroundState = LocalBackgroundState.current
    LaunchedEffect(Unit) {
        backgroundState.isBlur = false
    }
    // UI state
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState) {
        when (uiState) {
            // Navigate to Around Me
            is SplashState.NavigateToAroundMe -> {
                onNavigateToAroundMe()
                viewModel.resetState()
            }
            // Navigate to Log In
            is SplashState.NavigateToLogIn -> {
                onNavigateToLogIn()
                viewModel.resetState()
            }
            // Navigate to Offline
            is SplashState.NavigateToOffline -> {
                onNavigateToOffline()
                viewModel.resetState()
            }
            // Other cases
            else -> Unit
        }
    }
    // Render view
    SplashView(uiState)
}

/**
 * Splash view
 *
 * @param uiState SplashState
 */
@Composable
fun SplashView(
    uiState: SplashState
) {
    // Screen information
    val windowInfo = LocalWindowInfo.current
    val screenHeight = windowInfo.containerSize.height
    // Logo initial position (above the visible area)
    val logoOffsetY = -screenHeight.toFloat()
    // Logo animation (bouncy drop)
    val logoAnimation = remember { Animatable(logoOffsetY) }
    // On first composition
    LaunchedEffect(Unit) {
        // 500 ms pause
        delay(500)
        // Start logo animation
        logoAnimation.animateTo(
            targetValue = -60f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessVeryLow
            )
        )
    }
    // Box
    Box(modifier = Modifier.fillMaxSize()) {
        // Card
        CustomCard(
            modifier = Modifier
                .align(Alignment.Center)
                .offset { IntOffset(x = 0, y = logoAnimation.value.roundToInt()) },
            border = BorderStroke(0.dp, Transparent)
        ) {
            // Logo
            Image(
                painter = painterResource(id = R.drawable.logo_stp),
                contentDescription = stringResource(R.string.splash_img),
                modifier = Modifier
                    .size(120.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }
        // Loading indicator
        if (uiState is SplashState.Loading) {
            CustomLoading(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 100.dp)
                    .size(50.dp)
            )
        }
    }
}
