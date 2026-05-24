package fr.stp.presentation.feature.auth.login

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.stp.R
import fr.stp.presentation.component.base.CustomButton
import fr.stp.presentation.component.base.CustomCard
import fr.stp.presentation.component.base.CustomImageButton
import fr.stp.presentation.component.base.CustomLoading
import fr.stp.presentation.component.base.CustomToast
import fr.stp.presentation.core.LocalBackgroundState
import fr.stp.presentation.style.Transparent
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

/**
 * Log In screen
 *
 * @param onNavigateToAroundMe () -> Unit
 * @param onNavigateToSignUp () -> Unit
 * @param viewModel LogInViewModel
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun LogInScreen(
    onNavigateToAroundMe: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    viewModel: LogInViewModel = koinViewModel()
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
            // Clear error message
            is LogInState.Error -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Navigate to Around Me
            is LogInState.NavigateToAroundMe -> {
                onNavigateToAroundMe()
                viewModel.resetState()
            }
            // Navigate to Sign Up
            is LogInState.NavigateToSignUp -> {
                onNavigateToSignUp()
                viewModel.resetState()
            }
            // Other cases
            else -> Unit
        }
    }
    // Form fields state
    val email by viewModel.email
    val password by viewModel.password
    // Render view
    LogInView(
        isLandscape = isLandscape,
        uiState = uiState,
        email = email,
        password = password,
        onEmailChange = viewModel::updateEmail,
        onPasswordChange = viewModel::updatePassword,
        onLogInClassicalClick = viewModel::onLogInClassicalClick,
        onLogInGoogleClick = viewModel::onLogInGoogleClick,
        onSignUpClick = viewModel::onSignUpClick
    )
}

/**
 * Log In view
 *
 * @param isLandscape Boolean
 * @param uiState LogInState
 * @param email String
 * @param password String
 * @param onEmailChange (String) -> Unit
 * @param onPasswordChange (String) -> Unit
 * @param onLogInClassicalClick (String, String) -> Unit
 * @param onLogInGoogleClick () -> Unit
 * @param onSignUpClick () -> Unit
 */
@Composable
fun LogInView(
    isLandscape: Boolean,
    uiState: LogInState,
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogInClassicalClick: (String, String) -> Unit,
    onLogInGoogleClick: () -> Unit,
    onSignUpClick: () -> Unit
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
                .padding(50.dp, 16.dp)
                .widthIn(max = 1500.dp)
                .heightIn(max = 1500.dp)
                .verticalScroll(rememberScrollState()),
            border = BorderStroke(0.dp, Transparent)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Title
                Text(
                    text = stringResource(id = R.string.login_title),
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(32.dp))
                // Based on the device orientation
                if (isLandscape) {
                    // Landscape layout
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Left column
                        Column(
                            modifier = Modifier
                                .widthIn(max = 400.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            // Form fields
                            FieldsBloc(
                                email = email,
                                onEmailChange = onEmailChange,
                                password = password,
                                onPasswordChange = onPasswordChange
                            )
                        }
                        Spacer(modifier = Modifier.width(50.dp))
                        // Right column
                        Column(
                            modifier = Modifier
                                .widthIn(max = 400.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            // Buttons
                            ButtonsBloc(
                                uiState = uiState,
                                email = email,
                                password = password,
                                onLogInClick = onLogInClassicalClick,
                                onLogInGoogleClick = onLogInGoogleClick,
                                onSignUpClick = onSignUpClick
                            )
                        }
                    }
                } else {
                    // Portrait layout
                    Column(
                        modifier = Modifier
                            .widthIn(max = 600.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Form fields
                        FieldsBloc(
                            email = email,
                            onEmailChange = onEmailChange,
                            password = password,
                            onPasswordChange = onPasswordChange
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        // Buttons
                        ButtonsBloc(
                            uiState = uiState,
                            email = email,
                            password = password,
                            onLogInClick = onLogInClassicalClick,
                            onLogInGoogleClick = onLogInGoogleClick,
                            onSignUpClick = onSignUpClick
                        )
                    }
                }
            }
        }
        // Error message
        if (uiState is LogInState.Error) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 50.dp)
            )
        }
        // Loading indicator
        if (uiState is LogInState.Loading) {
            CustomLoading(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 100.dp)
                    .size(50.dp)
            )
        }
    }
}

/**
 * Fields bloc
 *
 * @param email String
 * @param onEmailChange (String) -> Unit
 * @param password String
 * @param onPasswordChange (String) -> Unit
 */
@Composable
private fun FieldsBloc(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit
) {
    // Password visibility
    var passwordVisible by remember { mutableStateOf(false) }
    // Email
    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        textStyle = MaterialTheme.typography.bodyMedium,
        label = {
            Text(
                text = stringResource(id = R.string.auth_email),
                style = MaterialTheme.typography.bodyMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = stringResource(id = R.string.auth_email)
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        ),
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(14.dp))
    // Password
    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        textStyle = MaterialTheme.typography.bodyMedium,
        label = {
            Text(
                text = stringResource(id = R.string.auth_password),
                style = MaterialTheme.typography.bodyMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = stringResource(id = R.string.auth_password)
            )
        },
        trailingIcon = {
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = if (passwordVisible) stringResource(id = R.string.auth_hide_password) else stringResource(
                        id = R.string.auth_show_password
                    )
                )
            }
        },
        singleLine = true,
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

/**
 * Buttons
 *
 * @param uiState LogInState
 * @param email String
 * @param password String
 * @param onLogInClick (String, String) -> Unit
 * @param onLogInGoogleClick () -> Unit
 * @param onSignUpClick () -> Unit
 */
@Composable
private fun ButtonsBloc(
    uiState: LogInState,
    email: String,
    password: String,
    onLogInClick: (String, String) -> Unit,
    onLogInGoogleClick: () -> Unit,
    onSignUpClick: () -> Unit
) {
    // Log In button (classical flow)
    CustomButton(
        text = stringResource(id = R.string.login_connect),
        onClick = { onLogInClick(email, password) },
        enabled = email.isNotBlank() && password.isNotBlank() && uiState !is LogInState.Loading,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    )
    Spacer(modifier = Modifier.height(20.dp))
    // Log In button (Google flow)
    CustomImageButton(
        text = stringResource(id = R.string.login_google_connect),
        image = painterResource(id = R.drawable.logo_google),
        contentDescription = stringResource(id = R.string.login_logo_google),
        onClick = { onLogInGoogleClick() },
        enabled = uiState !is LogInState.Loading,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    )
    Spacer(modifier = Modifier.height(20.dp))
    // Sign Up button
    CustomButton(
        text = stringResource(id = R.string.login_signup),
        onClick = onSignUpClick,
        enabled = uiState !is LogInState.Loading,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    )
}
