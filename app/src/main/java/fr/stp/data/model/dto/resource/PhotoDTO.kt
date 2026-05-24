package fr.stp.data.model.dto.resource

/**
 * Photo DTO
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class PhotoDTO(
    var id: Int,
    var placeId: Int,
    var url: String,
    var description: String,
    var uploadDate: Long
)
