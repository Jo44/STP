package fr.stp.data.service

import android.content.Context
import com.google.gson.Gson
import fr.stp.R
import fr.stp.data.exception.APITimeOutException
import fr.stp.data.exception.APIUnavailableException
import fr.stp.data.exception.InvalidRequestException
import fr.stp.data.exception.RestrictedAccessException
import fr.stp.data.model.APIError
import fr.stp.data.model.IAPIErrorMapper
import fr.stp.domain.exception.UnknownException
import fr.stp.domain.platform.ILogger
import retrofit2.Response
import java.net.ConnectException
import java.net.SocketTimeoutException

/**
 * API service implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class APIService(
    private val context: Context,
    private val apiErrorMapper: IAPIErrorMapper,
    private val logger: ILogger
) : IAPIService {
    private val tag = "API_Service"

    /**
     * Call API and map response
     *
     * @param apiCall suspend () -> Response<T>
     * @return T?
     */
    override suspend fun <T> call(
        apiCall: suspend () -> Response<T>
    ): T? {
        return try {
            val response = apiCall.invoke()
            when (response.code()) {
                // Successful response
                200 -> response.body()
                // Successful response (without content)
                204 -> null
                // Restricted access
                401 -> throw RestrictedAccessException(context.getString(R.string.exception_restricted_access))
                // Precondition failed
                412 -> {
                    // Try to get custom exception
                    val errorBody = response.errorBody()?.string()
                    val exception = getCustomException(errorBody)
                    throw exception
                }
                // API unavailable
                503 -> throw APIUnavailableException(context.getString(R.string.exception_unavailable))
                // Unknown exception
                else -> {
                    logger.e(tag, "HTTP error : ${response.code()}")
                    throw UnknownException(context.getString(R.string.exception_unknown))
                }
            }
        } catch (ex: Exception) {
            if (ex is SocketTimeoutException || ex is ConnectException) {
                // API timeout (or connection failure)
                throw APITimeOutException(context.getString(R.string.exception_timeout))
            } else {
                throw ex
            }
        }
    }

    /**
     * Parse JSON response and map it to typed exception
     *
     * @param errorBody String?
     * @return Throwable
     */
    override suspend fun getCustomException(errorBody: String?): Throwable {
        var exception: Throwable
        if (!errorBody.isNullOrEmpty()) {
            try {
                // Parse JSON error envelope
                val errorResponse = Gson().fromJson(errorBody, APIError::class.java)
                // Map error response to exception
                exception = apiErrorMapper.getExceptionForCode(
                    errorResponse.code,
                    errorResponse.message,
                    context
                )
            } catch (ex: Exception) {
                logger.e(tag, "Error while parsing custom API error", ex)
                exception =
                    InvalidRequestException(context.getString(R.string.exception_invalid_request))
            }
        } else {
            logger.e(tag, "Custom API error body is null or empty")
            exception =
                InvalidRequestException(context.getString(R.string.exception_invalid_request))
        }
        return exception
    }
}
