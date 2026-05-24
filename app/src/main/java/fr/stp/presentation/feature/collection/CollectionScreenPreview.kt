package fr.stp.presentation.feature.collection

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.compose.rememberNavController
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.core.main.MainScreen
import fr.stp.presentation.preview.ScreenPreviews
import fr.stp.presentation.style.AppTheme

/**
 * Collection screen preview
 *
 * @param uiState CollectionState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CollectionScreen_Preview(uiState: CollectionState = CollectionState.Loading) {
    // Navigation controller
    val navController = rememberNavController()
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Render screen
    AppTheme {
        BackgroundImage(
            isBlur = false,
            content = {
                MainScreen(
                    navController = navController,
                    navigateToMainScreen = { },
                    content = {
                        CollectionView(
                            isLandscape = isLandscape,
                            uiState = uiState
                        )
                    }
                )
            }
        )
    }
}

/**
 * Previews
 */
@ScreenPreviews
@Composable
fun CollectionScreen_Preview_Initial() {
    CollectionScreen_Preview(CollectionState.Initial)
}

@ScreenPreviews
@Composable
fun CollectionScreen_Preview_Loading() {
    CollectionScreen_Preview(CollectionState.Loading)
}

@ScreenPreviews
@Composable
fun CollectionScreen_Preview_Success() {
    CollectionScreen_Preview(CollectionState.Success("Collections have been successfully retrieved"))
}

@ScreenPreviews
@Composable
fun CollectionScreen_Preview_Error() {
    CollectionScreen_Preview(CollectionState.Error("An error has occurred"))
}
