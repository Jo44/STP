package fr.stp.domain.usecase.bugreport

import fr.stp.domain.platform.ILogger
import fr.stp.domain.repository.IBugReportRepository

/**
 * Submit bug report use-case
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class SubmitBugReportUC(
    private val bugReportRepository: IBugReportRepository,
    private val logger: ILogger
) {
    private val tag = "Submit_BugReport_UC"

    /**
     * Submit
     *
     * @param description String
     */
    suspend fun submit(description: String) {
        logger.i(tag, "Submit bug report")
        try {
            bugReportRepository.sendBugReport(description)
            logger.i(tag, "Bug report submitted")
        } catch (ex: Exception) {
            logger.e(tag, "Error while submitting bug report", ex)
            throw ex
        }
    }
}
