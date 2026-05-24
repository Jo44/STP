package fr.stp.data.model

import android.content.Context

/**
 * API error mapper interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IAPIErrorMapper {
    /**
     * Build exception that match the API error code
     *
     * @param code String
     * @param message String
     * @param context Context
     * @return Exception
     */
    suspend fun getExceptionForCode(code: String, message: String, context: Context): Exception
}
