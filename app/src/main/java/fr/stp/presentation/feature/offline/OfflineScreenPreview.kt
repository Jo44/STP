package fr.stp.presentation.feature.offline

import androidx.compose.runtime.Composable
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.preview.ScreenPreviews
import fr.stp.presentation.style.AppTheme

/**
 * Offline screen preview
 *
 * @param uiState OfflineState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun OfflineScreen_Preview(uiState: OfflineState = OfflineState.Initial) {
    // Render screen
    AppTheme {
        BackgroundImage(
            isBlur = true,
            content = {
                OfflineView(
                    uiState = uiState,
                    onCloseClick = { },
                    onRetryClick = { }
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
fun OfflineScreen_Preview_Initial() {
    OfflineScreen_Preview(OfflineState.Initial)
}

@ScreenPreviews
@Composable
fun OfflineScreen_Preview_Loading() {
    OfflineScreen_Preview(OfflineState.Loading)
}

@ScreenPreviews
@Composable
fun OfflineScreen_Preview_Error() {
    OfflineScreen_Preview(OfflineState.Error("The service is unavailable"))
}
