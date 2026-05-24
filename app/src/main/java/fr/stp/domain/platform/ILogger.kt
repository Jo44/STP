package fr.stp.domain.platform

/**
 * Logger interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface ILogger {
    /**
     * Log debug message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    fun d(tag: String, message: String, throwable: Throwable? = null)

    /**
     * Log information message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    fun i(tag: String, message: String, throwable: Throwable? = null)

    /**
     * Log error message
     *
     * @param tag String
     * @param message String
     * @param throwable Throwable?
     * @return Unit
     */
    fun e(tag: String, message: String, throwable: Throwable? = null)
}
