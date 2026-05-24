package fr.stp.data.repository

import fr.stp.data.datasource.inter.IBugReportDatasource
import fr.stp.data.mapper.toBugReport
import fr.stp.data.model.dto.bugreport.BugReportDTO
import fr.stp.domain.exception.FunctionalException
import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IBugReportRepository
import fr.stp.domain.service.ILogCollector
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody

/**
 * Bug report repository implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class BugReportRepository(
    private val bugReportDatasource: IBugReportDatasource,
    private val logCollector: ILogCollector,
    private val logger: ILogger
) : IBugReportRepository {
    private val tag = "BugReport_Repository"

    /**
     * Send bug report
     *
     * @param description String
     * @return Unit
     */
    override suspend fun sendBugReport(description: String) {
        logger.i(tag, "Sending bug report")
        withContext(Dispatchers.IO) {
            try {
                // Stop log collector
                logCollector.stopCollecting()
                // Get log file
                val logFile = logCollector.getLogFile()
                // Set request
                val requestFile =
                    logFile.asRequestBody("application/octet-stream".toMediaTypeOrNull())
                val logPart =
                    MultipartBody.Part.createFormData("bug_file", logFile.name, requestFile)
                val descriptionPart = description.toRequestBody("text/plain".toMediaTypeOrNull())
                // Send bug report
                val response = bugReportDatasource.sendBugReport(logPart, descriptionPart)
                    ?.toBugReport()
                    ?: BugReportDTO(false, System.currentTimeMillis()).toBugReport()
                // Restart log collector
                logCollector.startCollecting()
                // Log
                if (response.collected) {
                    logger.i(tag, "Bug report sent successfully")
                } else {
                    throw FunctionalException("Failed to send bug report")
                }
            } catch (ex: Exception) {
                logCollector.startCollecting()
                when (ex) {
                    is FunctionalException -> throw ex
                    else -> {
                        val errorMessage = "Error while sending bug report"
                        logger.e(tag, errorMessage, ex)
                        throw FunctionalException(errorMessage)
                    }
                }
            }
        }
    }
}
