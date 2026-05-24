package fr.stp.data.datasource.inter

import fr.stp.data.model.dto.bugreport.BugReportDTO
import okhttp3.MultipartBody
import okhttp3.RequestBody

/**
 * Bug report datasource interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IBugReportDatasource {
    /**
     * Send bug report
     *
     * @param logFile MultipartBody.Part
     * @param description RequestBody
     * @return BugReportDTO?
     */
    suspend fun sendBugReport(logFile: MultipartBody.Part, description: RequestBody): BugReportDTO?
}
