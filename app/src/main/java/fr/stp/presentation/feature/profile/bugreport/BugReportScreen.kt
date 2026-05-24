package fr.stp.presentation.feature.profile.bugreport

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.stp.R
import fr.stp.presentation.component.base.CustomButton
import fr.stp.presentation.component.base.CustomCard
import fr.stp.presentation.component.base.CustomIconButton
import fr.stp.presentation.component.base.CustomLoading
import fr.stp.presentation.component.base.CustomToast
import fr.stp.presentation.core.LocalBackgroundState
import fr.stp.presentation.style.Transparent
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

/**
 * Bug report screen
 *
 * @param onNavigateToAroundMe () -> Unit
 * @param onNavigateToCollection () -> Unit
 * @param onNavigateToCommunity () -> Unit
 * @param onNavigateToProfile (Boolean) -> Unit
 * @param onNavigateToLogIn () -> Unit
 * @param viewModel BugReportViewModel
 * 
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun BugReportScreen(
    onNavigateToAroundMe: () -> Unit,
    onNavigateToCollection: () -> Unit,
    onNavigateToCommunity: () -> Unit,
    onNavigateToProfile: (Boolean) -> Unit,
    onNavigateToLogIn: () -> Unit,
    viewModel: BugReportViewModel = koinViewModel()
) {
    // Background state
    val backgroundState = LocalBackgroundState.current
    LaunchedEffect(Unit) {
        backgroundState.isBlur = true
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
            // Redirect after success
            is BugReportState.Success -> {
                coroutineScope.launch {
                    onNavigateToProfile(true)
                    viewModel.resetState()
                }
            }
            // Clear error message
            is BugReportState.Error -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Navigate to Profile
            is BugReportState.NavigateToProfile -> {
                onNavigateToProfile(false)
                viewModel.resetState()
            }
            // Navigate to Log In
            is BugReportState.NavigateToLogIn -> {
                onNavigateToLogIn()
                viewModel.resetState()
            }
            // Other cases
            else -> Unit
        }
    }
    // Form field
    val description by viewModel.description
    // Render view
    BugReportView(
        isLandscape = isLandscape,
        uiState = uiState,
        description = description,
        onDescriptionChange = viewModel::updateDescription,
        onSendClick = viewModel::onSendClick,
        onBackClick = viewModel::onBackClick
    )
}

/**
 * Bug report view
 *
 * @param isLandscape Boolean
 * @param uiState BugReportState
 * @param description String
 * @param onDescriptionChange (String) -> Unit
 * @param onSendClick () -> Unit
 * @param onBackClick () -> Unit
 */
@Composable
fun BugReportView(
    isLandscape: Boolean,
    uiState: BugReportState,
    description: String,
    onDescriptionChange: (String) -> Unit,
    onSendClick: () -> Unit,
    onBackClick: () -> Unit
) {
    // Box
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Card
        CustomCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(50.dp, 70.dp)
                .widthIn(max = 1500.dp)
                .heightIn(max = 1500.dp)
                .verticalScroll(rememberScrollState()),
            border = BorderStroke(0.dp, Transparent)
        ) {
            // Fixed-width column
            Column(
                modifier = Modifier
                    .widthIn(max = 800.dp)
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Title
                Row {
                    Icon(
                        imageVector = Icons.Filled.BugReport,
                        contentDescription = "Bug",
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.widthIn(16.dp))
                    Text(
                        text = stringResource(R.string.bug_report_header),
                        style = MaterialTheme.typography.headlineMedium,
                    )
                    Spacer(modifier = Modifier.widthIn(16.dp))
                    Icon(
                        imageVector = Icons.Filled.BugReport,
                        contentDescription = "Bug",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(32.dp))
                // Message
                Text(
                    text = stringResource(R.string.bug_report_subheader),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(32.dp))
                // Description
                OutlinedTextField(
                    value = description,
                    onValueChange = onDescriptionChange,
                    textStyle = MaterialTheme.typography.bodyMedium,
                    label = {
                        Text(
                            text = stringResource(R.string.bug_report_description),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    placeholder = {
                        Text(
                            text = stringResource(R.string.bug_report_description_placeholder),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 5,
                    maxLines = 10,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                    )
                )
                Spacer(modifier = Modifier.height(32.dp))
                // Send button
                CustomIconButton(
                    text = stringResource(id = R.string.bug_report_send),
                    icon = Icons.AutoMirrored.Filled.Send,
                    contentDescription = stringResource(R.string.send),
                    onClick = onSendClick,
                    enabled = description.isNotBlank() && uiState !is BugReportState.Loading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                // Back button
                CustomButton(
                    text = stringResource(id = R.string.back),
                    onClick = onBackClick,
                    enabled = uiState !is BugReportState.Loading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                )
                Spacer(modifier = Modifier.height(32.dp))
                // Legal information
                Text(
                    text = stringResource(R.string.bug_report_info),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
        // Error message
        if (uiState is BugReportState.Error) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 50.dp else 0.dp)
            )
        }
        // Loading indicator
        if (uiState is BugReportState.Loading) {
            CustomLoading(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 100.dp else 50.dp)
                    .size(50.dp)
            )
        }
    }
}
