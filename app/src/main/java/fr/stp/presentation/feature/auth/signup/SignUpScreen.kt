package fr.stp.presentation.feature.auth.signup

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
import androidx.compose.material.icons.filled.Person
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
import fr.stp.presentation.component.base.CustomLoading
import fr.stp.presentation.component.base.CustomToast
import fr.stp.presentation.core.LocalBackgroundState
import fr.stp.presentation.style.Transparent
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

/**
 * Sign Up screen
 *
 * @param onNavigateToAroundMe () -> Unit
 * @param onNavigateToLogIn () -> Unit
 * @param viewModel SignUpViewModel
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun SignUpScreen(
    onNavigateToAroundMe: () -> Unit,
    onNavigateToLogIn: () -> Unit,
    viewModel: SignUpViewModel = koinViewModel()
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
            is SignUpState.Error -> {
                coroutineScope.launch {
                    delay(2000)
                    viewModel.resetState()
                }
            }
            // Navigate to Around Me
            is SignUpState.NavigateToAroundMe -> {
                onNavigateToAroundMe()
                viewModel.resetState()
            }
            // Navigate to Log In
            is SignUpState.NavigateToLogIn -> {
                onNavigateToLogIn()
                viewModel.resetState()
            }
            // Other cases
            else -> Unit
        }
    }
    // Form fields state
    val name by viewModel.name
    val email by viewModel.email
    val password by viewModel.password
    val confirmPassword by viewModel.confirmPassword
    // Render view
    SignUpView(
        isLandscape = isLandscape,
        uiState = uiState,
        name = name,
        email = email,
        password = password,
        confirmPassword = confirmPassword,
        onNameChange = viewModel::updateName,
        onEmailChange = viewModel::updateEmail,
        onPasswordChange = viewModel::updatePassword,
        onConfirmPasswordChange = viewModel::updateConfirmPassword,
        onSignUpClick = viewModel::onSignUpClick,
        onLogInClick = viewModel::onLogInClick
    )
}

/**
 * Sign Up view
 *
 * @param isLandscape Boolean
 * @param uiState SignUpState
 * @param name String
 * @param email String
 * @param password String
 * @param confirmPassword String
 * @param onNameChange (String) -> Unit
 * @param onEmailChange (String) -> Unit
 * @param onPasswordChange (String) -> Unit
 * @param onConfirmPasswordChange (String) -> Unit
 * @param onSignUpClick (String, String, String, String) -> Unit
 * @param onLogInClick () -> Unit
 */
@Composable
fun SignUpView(
    isLandscape: Boolean,
    uiState: SignUpState,
    name: String,
    email: String,
    password: String,
    confirmPassword: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onSignUpClick: (String, String, String, String) -> Unit,
    onLogInClick: () -> Unit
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
                    text = stringResource(id = R.string.signup_title),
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
                                name = name,
                                onNameChange = onNameChange,
                                email = email,
                                onEmailChange = onEmailChange,
                                password = password,
                                onPasswordChange = onPasswordChange,
                                confirmPassword = confirmPassword,
                                onConfirmPasswordChange = onConfirmPasswordChange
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
                                name = name,
                                email = email,
                                password = password,
                                confirmPassword = confirmPassword,
                                onSignUpClick = onSignUpClick,
                                onLogInClick = onLogInClick
                            )
                        }
                    }
                } else {
                    // Portrait layout
                    Column(
                        modifier = Modifier
                            .widthIn(max = 400.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Form fields
                        FieldsBloc(
                            name = name,
                            onNameChange = onNameChange,
                            email = email,
                            onEmailChange = onEmailChange,
                            password = password,
                            onPasswordChange = onPasswordChange,
                            confirmPassword = confirmPassword,
                            onConfirmPasswordChange = onConfirmPasswordChange
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        // Buttons
                        ButtonsBloc(
                            uiState = uiState,
                            name = name,
                            email = email,
                            password = password,
                            confirmPassword = confirmPassword,
                            onSignUpClick = onSignUpClick,
                            onLogInClick = onLogInClick
                        )
                    }
                }
            }
        }
        // Error message
        if (uiState is SignUpState.Error) {
            CustomToast(
                message = uiState.message,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 50.dp)
            )
        }
        // Loading indicator
        if (uiState is SignUpState.Loading) {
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
 * Form fields
 *
 * @param name String
 * @param onNameChange (String) -> Unit
 * @param email String
 * @param onEmailChange (String) -> Unit
 * @param password String
 * @param onPasswordChange (String) -> Unit
 * @param confirmPassword String
 * @param onConfirmPasswordChange (String) -> Unit
 */
@Composable
private fun FieldsBloc(
    name: String,
    onNameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    confirmPassword: String,
    onConfirmPasswordChange: (String) -> Unit
) {
    // Passwords visibility
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    // Name
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        textStyle = MaterialTheme.typography.bodyMedium,
        label = {
            Text(
                text = stringResource(id = R.string.signup_name),
                style = MaterialTheme.typography.bodyMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = stringResource(id = R.string.signup_name)
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        ),
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(14.dp))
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
    Spacer(modifier = Modifier.height(14.dp))
    // Password confirmation
    OutlinedTextField(
        value = confirmPassword,
        onValueChange = onConfirmPasswordChange,
        textStyle = MaterialTheme.typography.bodyMedium,
        label = {
            Text(
                text = stringResource(id = R.string.signup_password_confirm),
                style = MaterialTheme.typography.bodyMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = stringResource(id = R.string.signup_password_confirm)
            )
        },
        trailingIcon = {
            IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                Icon(
                    imageVector = if (confirmPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = if (confirmPasswordVisible) stringResource(id = R.string.auth_hide_password) else stringResource(
                        id = R.string.auth_show_password
                    )
                )
            }
        },
        singleLine = true,
        visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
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
 * @param uiState SignUpState
 * @param name String
 * @param email String
 * @param password String
 * @param confirmPassword String
 * @param onSignUpClick (String, String, String, String) -> Unit
 * @param onLogInClick () -> Unit
 */
@Composable
private fun ButtonsBloc(
    uiState: SignUpState,
    name: String,
    email: String,
    password: String,
    confirmPassword: String,
    onSignUpClick: (String, String, String, String) -> Unit,
    onLogInClick: () -> Unit
) {
    // Sign Up button
    CustomButton(
        text = stringResource(id = R.string.signup_signup),
        onClick = {
            onSignUpClick(
                name,
                email,
                password,
                confirmPassword
            )
        },
        enabled = name.isNotBlank() && email.isNotBlank() && password.isNotBlank() && confirmPassword.isNotBlank() && uiState !is SignUpState.Loading,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    )
    Spacer(modifier = Modifier.height(20.dp))
    // Log In button
    CustomButton(
        text = stringResource(id = R.string.signup_have_account),
        onClick = onLogInClick,
        enabled = uiState !is SignUpState.Loading,
        modifier = Modifier.fillMaxWidth()
    )
}
