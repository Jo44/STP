package fr.stp.presentation.preview

import fr.stp.domain.platform.ILogger

/**
 * Preview logger
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class PreviewLogger : ILogger {
    /**
     * Log debug message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    override fun d(tag: String, message: String, throwable: Throwable?) {}

    /**
     * Log information message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    override fun i(tag: String, message: String, throwable: Throwable?) {}

    /**
     * Log error message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    override fun e(tag: String, message: String, throwable: Throwable?) {}
}
