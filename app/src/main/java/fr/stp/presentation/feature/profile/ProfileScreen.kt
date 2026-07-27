package fr.stp.presentation.feature.profile

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Diversity2
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.stp.R
import fr.stp.domain.model.auth.ProfileInfo
import fr.stp.presentation.component.base.CustomButton
import fr.stp.presentation.component.base.CustomCard
import fr.stp.presentation.component.base.CustomLoading
import fr.stp.presentation.component.base.CustomToast
import fr.stp.presentation.core.LocalBackgroundState
import fr.stp.presentation.style.DarkTransparent
import fr.stp.presentation.style.Transparent
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

/**
 * Profile screen
 *
 * @param onNavigateToBugReport () -> Unit
 * @param onNavigateToLogIn () -> Unit
 * @param viewModel ProfileViewModel
 * @param showReportSuccess Boolean
 * 
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun ProfileScreen(
    onNavigateToBugReport: () -> Unit,
    onNavigateToLogIn: () -> Unit,
    viewModel: ProfileViewModel = koinViewModel(),
    showReportSuccess: Boolean = false
) {
    // Background state
    val backgroundState = LocalBackgroundState.current
    LaunchedEffect(Unit) {
        backgroundState.isBlur = true
    }
    // Device orientation
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Bug report success message
    LaunchedEffect(Unit) {
        if (showReportSuccess) {
            delay(500)
            viewModel.onReportSuccess()
        }
    }
    // Coroutine scope
    val coroutineScope = rememberCoroutineScope()
    // Profile info
    val profileInfo by viewModel.profileInfo.collectAsStateWithLifecycle()
    // UI state
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState) {
        when (uiState) {
            // Clear success message
            is ProfileState.Success -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Clear error message
            is ProfileState.Error -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Navigate to Bug Report
            is ProfileState.NavigateToBugReport -> {
                onNavigateToBugReport()
                viewModel.resetState()
            }
            // Navigate to Log In
            is ProfileState.NavigateToLogIn -> {
                onNavigateToLogIn()
                viewModel.resetState()
            }
            // Other cases
            else -> Unit
        }
    }
    // Render view
    ProfileView(
        isLandscape = isLandscape,
        uiState = uiState,
        profileInfo = profileInfo,
        onBugReportClick = viewModel::onBugReportClick,
        onLogOutClick = viewModel::onLogOutClick
    )
}

/**
 * Profile view
 *
 * @param isLandscape Boolean
 * @param uiState ProfileState
 * @param profileInfo ProfileInfo?
 * @param onBugReportClick () -> Unit
 * @param onLogOutClick () -> Unit
 */
@Composable
fun ProfileView(
    isLandscape: Boolean,
    uiState: ProfileState,
    profileInfo: ProfileInfo?,
    onBugReportClick: () -> Unit,
    onLogOutClick: () -> Unit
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
            // Based on the device orientation
            if (isLandscape) {
                // Landscape layout
                Row(
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(32.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // User information
                    Box(
                        modifier = Modifier
                            .weight(0.5f),
                    ) {
                        UserInfoCard(
                            name = profileInfo?.name ?: "",
                            email = profileInfo?.email ?: "",
                            isTourist = profileInfo?.isTouristOffice ?: false,
                            onLogOutClick = onLogOutClick
                        )
                    }
                    // Bug report
                    Box(
                        modifier = Modifier
                            .weight(0.5f)
                    ) {
                        ProfileBugReportCard(onBugReportClick)
                    }
                }
            } else {
                // Portrait layout
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(32.dp)
                ) {
                    // User information
                    UserInfoCard(
                        name = profileInfo?.name ?: "",
                        email = profileInfo?.email ?: "",
                        isTourist = profileInfo?.isTouristOffice ?: false,
                        onLogOutClick = onLogOutClick
                    )
                    // Bug report
                    ProfileBugReportCard(onBugReportClick)
                }
            }
        }
        // Success message
        if (uiState is ProfileState.Success) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 50.dp else 0.dp)
            )
        }
        // Error message
        if (uiState is ProfileState.Error) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 50.dp else 0.dp)
            )
        }
        // Loading indicator
        if (uiState is ProfileState.Loading) {
            CustomLoading(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (isLandscape) 100.dp else 50.dp)
                    .size(50.dp)
            )
        }
    }
}

/**
 * User information card
 *
 * @param name String
 * @param email String
 * @param isTourist Boolean
 * @param onLogOutClick () -> Unit
 */
@Composable
private fun UserInfoCard(
    name: String,
    email: String,
    isTourist: Boolean,
    onLogOutClick: () -> Unit
) {
    CustomCard(
        modifier = Modifier.fillMaxWidth(),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
        colors = CardDefaults.cardColors(DarkTransparent)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            // Title
            Text(
                text = stringResource(R.string.profile_info_title),
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Name
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "User",
                    modifier = Modifier.padding(end = 15.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            // Email
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = stringResource(R.string.auth_email),
                    modifier = Modifier.padding(end = 15.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = email,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            // Account type
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Diversity2,
                    contentDescription = "Account type",
                    modifier = Modifier.padding(end = 15.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(
                        if (isTourist) R.string.profile_tourist_account
                        else R.string.profile_standard_account
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            // Logout button
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp, 20.dp, 30.dp, 10.dp)
            ) {
                CustomButton(
                    text = stringResource(R.string.profile_logout),
                    onClick = onLogOutClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

/**
 * Bug report card
 *
 * @param onBugReportClick () -> Unit
 */
@Composable
private fun ProfileBugReportCard(onBugReportClick: () -> Unit) {
    CustomCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onBugReportClick() },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
        colors = CardDefaults.cardColors(DarkTransparent)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            // Title
            Text(
                text = stringResource(R.string.profile_bug_report_title),
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Message
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.BugReport,
                    contentDescription = "Bug",
                    modifier = Modifier.padding(end = 15.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Column {
                    Text(
                        text = stringResource(R.string.profile_bug_report_description),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
