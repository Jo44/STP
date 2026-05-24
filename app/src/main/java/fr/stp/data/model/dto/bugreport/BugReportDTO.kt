package fr.stp.data.model.dto.bugreport

import com.google.gson.annotations.SerializedName

/**
 * Bug report DTO
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class BugReportDTO(
    @SerializedName("collected") val collected: Boolean,
    @SerializedName("date") val date: Long
)
