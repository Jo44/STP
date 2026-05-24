package fr.stp.presentation.feature.profile.bugreport

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.compose.rememberNavController
import fr.stp.presentation.component.base.BackgroundImage
import fr.stp.presentation.core.main.MainScreen
import fr.stp.presentation.preview.ScreenPreviews
import fr.stp.presentation.style.AppTheme

/**
 * Bug report screen preview
 *
 * @param uiState BugReportState
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun BugReportScreen_Preview(uiState: BugReportState = BugReportState.Initial) {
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
                        BugReportView(
                            isLandscape = isLandscape,
                            uiState = uiState,
                            description = "",
                            onDescriptionChange = { },
                            onSendClick = { },
                            onBackClick = { }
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
fun BugReportScreen_Preview_Initial() {
    BugReportScreen_Preview(BugReportState.Initial)
}

@ScreenPreviews
@Composable
fun BugReportScreen_Preview_Loading() {
    BugReportScreen_Preview(BugReportState.Loading)
}

@ScreenPreviews
@Composable
fun BugReportScreen_Preview_Error() {
    BugReportScreen_Preview(BugReportState.Error("An error has occurred"))
}
