package fr.stp.domain.service

import java.io.File

/**
 * Log collector interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface ILogCollector {
    /**
     * Start background log collection from logcat
     *
     * @return Unit
     */
    fun startCollecting()

    /**
     * Build short device information header
     *
     * @return String
     */
    fun getDeviceInfos(): String

    /**
     * Stop background log collection loop
     *
     * @return Unit
     */
    fun stopCollecting()

    /**
     * Get log file
     *
     * @return File
     */
    fun getLogFile(): File

    /**
     * Get every .log file stored in log directory
     *
     * @return List<File>
     */
    fun getAllLogFiles(): List<File>

    /**
     * Delete older log files and keep only five most recent files
     *
     * @return Unit
     */
    fun cleanupOldLogs()
}
