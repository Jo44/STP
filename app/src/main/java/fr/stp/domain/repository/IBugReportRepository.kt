package fr.stp.domain.repository

/**
 * Bug report repository interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IBugReportRepository {
    /**
     * Send bug report
     *
     * @param description String
     * @return Unit
     */
    suspend fun sendBugReport(description: String)
}
