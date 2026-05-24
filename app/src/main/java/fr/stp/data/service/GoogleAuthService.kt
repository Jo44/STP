package fr.stp.data.service

import android.app.Activity
import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.NoCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import fr.stp.R
import fr.stp.domain.platform.ILogger

/**
 * Google authentication service implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GoogleAuthService(
    private val context: Context,
    private val logger: ILogger
) : IGoogleAuthService {
    private val tag = "Google_Auth_Service"

    // Credential Manager instance used for sign-in
    private val credentialManager = CredentialManager.create(context)

    // Store last credential response returned
    private var lastCredentialResponse: GetCredentialResponse? = null

    // True when user canceled last authentication attempt
    private var userCanceled = false

    // Temporary activity reference used while launching UI flows
    private var activityRef: Activity? = null

    // Failure reason for last sign-in attempt
    private var lastFailureReason: String = FAILURE_NONE

    /**
     * Set Activity used to present Google sign-in UI
     *
     * @param activity Activity
     * @return Unit
     */
    override fun setActivity(activity: Activity) {
        this.activityRef = activity
    }

    /**
     * Start Google sign-in flow
     *
     * @return Boolean
     */
    override suspend fun initSignIn(): Boolean {
        var initSuccess = false
        // Reset cancellation state before new attempt
        userCanceled = false
        lastFailureReason = FAILURE_NONE
        // Read bound activity reference
        val activity = activityRef
        if (activity != null) {
            try {
                // Build credential request
                val request = GetCredentialRequest.Builder()
                    .addCredentialOption(
                        GetGoogleIdOption.Builder()
                            .setServerClientId(context.getString(R.string.google_id))
                            .setFilterByAuthorizedAccounts(false)
                            .setAutoSelectEnabled(false)
                            .build()
                    )
                    .build()
                // Retrieve credential from Credential Manager
                lastCredentialResponse = credentialManager.getCredential(
                    request = request,
                    context = activity
                )
                initSuccess = true
                lastFailureReason = FAILURE_NONE
                logger.i(tag, "Credential retrieved successfully")
            } catch (ncex: NoCredentialException) {
                // No suitable credential is available for this account / device
                lastFailureReason = FAILURE_NO_CREDENTIAL
                logger.e(tag, "No credential available", ncex)
                lastCredentialResponse = null
                initSuccess = false
            } catch (gccex: GetCredentialCancellationException) {
                // User canceled Google authentication
                lastFailureReason = FAILURE_CANCELED
                logger.e(tag, "User canceled Google authentication", gccex)
                userCanceled = true
                lastCredentialResponse = null
                initSuccess = false
            } catch (ex: Exception) {
                // Unexpected error while retrieving credential
                lastFailureReason = FAILURE_UNKNOWN
                logger.e(tag, "Unexpected error while retrieving credential", ex)
                lastCredentialResponse = null
                initSuccess = false
            }
        } else {
            lastFailureReason = FAILURE_NO_ACTIVITY
            logger.e(tag, "No activity available")
        }
        return initSuccess
    }

    /**
     * Extract Google ID token string after successful sign-in
     *
     * @return String?
     */
    override suspend fun getGoogleIdToken(): String? {
        var googleIdToken: String? = null
        // Read bound activity reference
        val activity = activityRef
        if (activity != null) {
            // Skip token extraction if user already canceled flow
            if (!userCanceled) {
                try {
                    // Reuse stored credential response when available
                    if (lastCredentialResponse != null) {
                        // Consume cached response to obtain Google ID token
                        val response = lastCredentialResponse
                        lastCredentialResponse = null
                        googleIdToken = extractGoogleIdTokenFromCredential(response)
                    } else {
                        // Perform new credential request (auto-select path)
                        val request = GetCredentialRequest.Builder()
                            .addCredentialOption(
                                GetGoogleIdOption.Builder()
                                    .setServerClientId(context.getString(R.string.google_id))
                                    .setFilterByAuthorizedAccounts(false)
                                    .setAutoSelectEnabled(true)
                                    .build()
                            )
                            .build()
                        // Retrieve credential from Credential Manager
                        val response = credentialManager.getCredential(
                            request = request,
                            context = activity
                        )
                        // Extract Google ID token from response
                        googleIdToken = extractGoogleIdTokenFromCredential(response)
                    }
                } catch (gccex: GetCredentialCancellationException) {
                    // User canceled Google ID token retrieval
                    logger.e(tag, "User canceled Google ID token retrieval", gccex)
                    userCanceled = true
                } catch (ex: Exception) {
                    logger.e(tag, "Error while retrieving Google ID token", ex)
                }
            } else {
                // User already canceled flow
                logger.e(tag, "Google ID token retrieval skipped")
                googleIdToken = null
            }
        } else {
            // No activity available
            logger.e(tag, "No activity available")
        }
        // Clear activity reference after flow complete
        activityRef = null
        // Return Google ID token
        return googleIdToken
    }

    /**
     * Parse Google ID token from credential response
     *
     * @param credentialResponse GetCredentialResponse?
     * @return String?
     */
    private fun extractGoogleIdTokenFromCredential(credentialResponse: GetCredentialResponse?): String? {
        var googleIdToken: String? = null
        // Ensure credential response is not null
        if (credentialResponse != null) {
            val credential = credentialResponse.credential
            // Ensure credential type match GoogleIdTokenCredential
            if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                try {
                    // Extract Google ID token payload
                    val googleIdTokenCredential =
                        GoogleIdTokenCredential.createFrom(credential.data)
                    googleIdToken = googleIdTokenCredential.idToken
                    logger.i(tag, "Google ID token retrieved successfully")
                } catch (ex: Exception) {
                    logger.e(tag, "Error while extracting Google ID token", ex)
                }
            } else {
                logger.e(tag, "Unexpected credential type: ${credential.javaClass.simpleName}")
            }
        } else {
            logger.e(tag, "Credential response is null")
        }
        return googleIdToken
    }

    /**
     * Return true when user canceled last authentication attempt
     *
     * @return Boolean
     */
    override fun wasUserCanceled(): Boolean {
        return userCanceled
    }

    /**
     * Return failure reason for last sign-in attempt
     *
     * @return String
     */
    override fun getLastFailureReason(): String {
        return lastFailureReason
    }

    /**
     * Failure reasons for Google authentication
     */
    companion object {
        const val FAILURE_NONE = "NONE"
        const val FAILURE_NO_CREDENTIAL = "NO_CREDENTIAL"
        const val FAILURE_CANCELED = "CANCELED"
        const val FAILURE_NO_ACTIVITY = "NO_ACTIVITY"
        const val FAILURE_UNKNOWN = "UNKNOWN"
    }
}
