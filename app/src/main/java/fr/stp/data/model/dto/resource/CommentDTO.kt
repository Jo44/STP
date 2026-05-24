package fr.stp.data.model.dto.resource

/**
 * Comment DTO
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class CommentDTO(
    var id: Int,
    var owner: String,
    var rating: Float,
    var message: String,
    var creationDate: Long
)
