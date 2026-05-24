package fr.stp.data.interceptor

import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.repository.IAuthRepository
import fr.stp.domain.state.IAuthState
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okhttp3.Interceptor
import okhttp3.Interceptor.Chain
import okhttp3.Request
import okhttp3.Response
import java.net.HttpURLConnection

/**
 * Authentication interceptor
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class AuthInterceptor(
    private val authState: IAuthState,
    private val authRepository: IAuthRepository,
    private val userPreference: IUserPreference,
    private val logger: ILogger
) : Interceptor {
    private val tag = "Auth_Interceptor"
    private val refreshMutex = Mutex()

    /**
     * Intercept requests and add JWT when required
     *
     * @param chain Chain
     * @return Response
     */
    override fun intercept(chain: Chain): Response {
        var response: Response
        // Retrieve original request
        val originalRequest = chain.request()
        // Check whether request requires authentication
        if (!requiresAuthentication(originalRequest)) {
            logger.i(tag, "-> No authentication required => Access granted")
            response = chain.proceed(originalRequest)
        } else {
            // Retrieve JWT from user preference
            var jwt = runBlocking { userPreference.getJWT() }
            if (jwt.isNullOrEmpty()) {
                // Refresh tokens
                jwt = refreshTokens()
            }
            // Check whether JWT is now valid
            if (!jwt.isNullOrEmpty()) {
                // Add JWT to the header authorization
                val authenticatedRequest = originalRequest.newBuilder()
                    .header("Authorization", "Bearer $jwt")
                    .build()
                // Execute authenticated request
                response = chain.proceed(authenticatedRequest)
                // If response code is 401, try to refresh authentication
                if (response.code == HttpURLConnection.HTTP_UNAUTHORIZED) {
                    logger.i(tag, "-> JWT expired => Attempting refresh")
                    // Close current response
                    response.close()
                    // Refresh tokens
                    jwt = refreshTokens()
                    if (!jwt.isNullOrEmpty()) {
                        // Create new request
                        val newRequest = originalRequest.newBuilder()
                            .header("Authorization", "Bearer $jwt")
                            .build()
                        // Execute request with fresh JWT
                        response = chain.proceed(newRequest)
                    } else {
                        // Otherwise, request authentication
                        logger.e(tag, "-> Could not obtain a valid JWT => Authentication required")
                        // Clear local data
                        runBlocking { userPreference.clearDatas() }
                        // Request authentication
                        authState.require()
                        // Return authentication error response (HTTP 401)
                        response = chain.proceed(originalRequest)
                    }
                }
            } else {
                // JWT still not valid
                logger.e(tag, "-> Could not obtain a valid JWT => Authentication required")
                // Clear local data
                runBlocking { userPreference.clearDatas() }
                // Request authentication
                authState.require()
                // Return authentication error response (HTTP 401)
                response = chain.proceed(originalRequest)
            }
        }
        return response
    }

    /**
     * Determine whether request requires authentication
     *
     * @param request Request
     * @return Boolean
     */
    private fun requiresAuthentication(request: Request): Boolean {
        val path = request.url.encodedPath
        return !path.contains("auth/")
    }

    /**
     * Try to refresh tokens following hierarchy :
     * JWT <- STPT <- Refresh Token
     *
     * @return String?
     */
    private fun refreshTokens(): String? = runBlocking {
        refreshMutex.withLock {
            try {
                var result: String? = null
                // Check if JWT is now valid (it might have been refreshed by another thread)
                val currentJwt = userPreference.getJWT()
                if (!currentJwt.isNullOrEmpty()) {
                    logger.i(tag, "-> JWT already refreshed by another request")
                    return@runBlocking currentJwt
                }
                // Retrieve STPT from user preference
                var stpt = userPreference.getSTPT()
                if (stpt.isNullOrEmpty()) {
                    // Try to refresh STPT
                    logger.i(tag, "-> STPT expired => Attempting refresh")
                    // Retrieve refresh token
                    val refreshToken = userPreference.getRefreshToken()
                    if (!refreshToken.isNullOrEmpty()) {
                        // Retrieve new STPT using refresh token
                        val refreshedStpt = authRepository.refreshSTPT(refreshToken)
                        if (!refreshedStpt?.token.isNullOrEmpty()) {
                            // Save new STPT
                            stpt = refreshedStpt.token
                            userPreference.setSTPT(stpt)
                            logger.i(tag, "-> STPT refreshed successfully => Continue")
                        } else {
                            logger.i(
                                tag,
                                "-> Could not obtain a valid STPT => Authentication required"
                            )
                        }
                    } else {
                        logger.i(
                            tag,
                            "-> Could not obtain a valid refresh token => Authentication required"
                        )
                    }
                }
                // Check whether STPT is now valid
                if (!stpt.isNullOrEmpty()) {
                    // Retrieve new JWT
                    val refreshedJwt = authRepository.refreshJWT(stpt)
                    if (!refreshedJwt?.token.isNullOrEmpty()) {
                        // Save new JWT
                        result = refreshedJwt.token
                        userPreference.setJWT(result)
                        logger.i(tag, "-> JWT refreshed successfully => Continue")
                    } else {
                        logger.i(
                            tag,
                            "-> Could not refresh JWT with STPT => Authentication required"
                        )
                    }
                }
                result
            } catch (ex: Exception) {
                logger.e(tag, "-> Error during token refresh", ex)
                null
            }
        }
    }
}
