package fr.stp.data.service

import android.content.Context
import android.os.Build
import android.os.Process
import fr.stp.R
import fr.stp.domain.platform.ILogger
import fr.stp.domain.service.ILogCollector
import java.io.BufferedReader
import java.io.File
import java.io.FileWriter
import java.io.IOException
import java.io.InputStreamReader
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Log collector implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class LogCollector(
    private val context: Context,
    private val logger: ILogger
) : ILogCollector {
    private val tag = "Log_Collector"
    private val logDirectory: File = File(context.getExternalFilesDir(null), "logs")
    private val logFile: File
    private var isCollecting = false
    private val processId = Process.myPid()

    /**
     * Initialization
     */
    init {
        // Create log directory when missing
        if (!logDirectory.exists()) {
            logDirectory.mkdirs()
        }
        // Create new timestamped log file
        val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(Date())
        logFile = File(logDirectory, "stp_$timestamp.log")
        logger.i(tag, "Log file initialized : ${logFile.absolutePath}")
    }

    /**
     * Start background log collection from logcat
     *
     * @return Unit
     */
    override fun startCollecting() {
        if (!isCollecting) {
            isCollecting = true
            // Start worker thread for log collection
            Thread {
                try {
                    // Continuously drain Logcat while enabled
                    collectLogs()
                } catch (ex: Exception) {
                    logger.e(tag, "Error while collecting logs", ex)
                }
            }.start()
            logger.i(tag, "Log collection started")
        }
    }

    /**
     * Read logcat lines and append matching entries to log file
     *
     * @return Unit
     */
    private fun collectLogs() {
        try {
            // Execute logcat dump command
            val process = Runtime.getRuntime().exec("logcat -d")
            // Wrap process output stream for line-by-line reading
            val bufferedReader = BufferedReader(InputStreamReader(process.inputStream))
            // Write device information at top of log file
            FileWriter(logFile, true).use { writer ->
                writer.append(getDeviceInfos())
            }
            // Read log lines and filter them
            var line = bufferedReader.readLine()
            FileWriter(logFile, true).use { writer ->
                while (line != null && isCollecting) {
                    // Keep lines that belong to this package or process id
                    if (line.contains(context.packageName) || line.contains(" $processId ")) {
                        writer.append(line).append('\n')
                    }
                    line = bufferedReader.readLine()
                }
            }
            // Close reader when finished
            bufferedReader.close()
        } catch (ioex: IOException) {
            logger.e(tag, "Error while collecting logs", ioex)
        }
    }

    /**
     * Build short device information header
     *
     * @return String
     */
    override fun getDeviceInfos(): String {
        val info = StringBuilder()
        try {
            info.append("==== DEVICE INFORMATION ====\n")
            info.append("Manufacturer: ${Build.MANUFACTURER}\n")
            info.append("Model: ${Build.MODEL}\n")
            info.append("Device: ${Build.DEVICE}\n")
            info.append("Android version: ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})\n")
            info.append("App version: ${context.getString(R.string.app_version)}\n")
            info.append("====================================\n\n")
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving device information", ex)
        }
        return info.toString()
    }

    /**
     * Stop background log collection loop
     *
     * @return Unit
     */
    override fun stopCollecting() {
        isCollecting = false
        logger.i(tag, "Log collection stopped")
    }

    /**
     * Get log file
     *
     * @return File
     */
    override fun getLogFile(): File {
        return logFile
    }

    /**
     * Get every .log file stored in log directory
     *
     * @return List<File>
     */
    override fun getAllLogFiles(): List<File> {
        return logDirectory.listFiles()?.filter { it.name.endsWith(".log") } ?: emptyList()
    }

    /**
     * Delete older log files and keep only five most recent files
     *
     * @return Unit
     */
    override fun cleanupOldLogs() {
        // Sort log files by last modification time (newest first)
        val files = getAllLogFiles().sortedByDescending { it.lastModified() }
        if (files.size > 5) {
            // Delete every file beyond five newest entries
            files.subList(5, files.size).forEach { it.delete() }
            logger.i(tag, "${files.size - 5} old log files deleted")
        }
    }
}
