package fr.stp.data.datasource.impl

import fr.stp.data.datasource.inter.IBugReportDatasource
import fr.stp.data.model.dto.bugreport.BugReportDTO
import fr.stp.data.service.IAPIEndpoints
import fr.stp.data.service.IAPIService
import okhttp3.MultipartBody
import okhttp3.RequestBody

/**
 * Bug report datasource implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class BugReportDatasource(
    private val endpoint: IAPIEndpoints,
    private val service: IAPIService
) : IBugReportDatasource {
    /**
     * Send bug report
     *
     * @param logFile MultipartBody.Part
     * @param description RequestBody
     * @return BugReportDTO?
     */
    override suspend fun sendBugReport(
        logFile: MultipartBody.Part,
        description: RequestBody
    ): BugReportDTO? =
        service.call { endpoint.sendBugReport(logFile, description) }
}
