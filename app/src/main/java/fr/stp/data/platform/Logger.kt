package fr.stp.data.platform

import android.util.Log
import fr.stp.domain.platform.ILogger

/**
 * Logger implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class Logger : ILogger {
    /**
     * Log debug message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    override fun d(tag: String, message: String, throwable: Throwable?) {
        Log.d(tag, message, throwable)
    }

    /**
     * Log information message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    override fun i(tag: String, message: String, throwable: Throwable?) {
        Log.i(tag, message, throwable)
    }

    /**
     * Log error message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    override fun e(tag: String, message: String, throwable: Throwable?) {
        Log.e(tag, message, throwable)
    }
}
