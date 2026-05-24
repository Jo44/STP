package fr.stp.data.service

import retrofit2.Response

/**
 * API service interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IAPIService {
    /**
     * Call API and map response
     *
     * @param apiCall suspend () -> Response<T>
     * @return T?
     */
    suspend fun <T> call(apiCall: suspend () -> Response<T>): T?

    /**
     * Parse JSON response and map it to typed exception
     *
     * @param errorBody String?
     * @return Throwable
     */
    suspend fun getCustomException(errorBody: String?): Throwable
}
