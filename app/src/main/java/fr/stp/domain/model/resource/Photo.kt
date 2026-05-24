package fr.stp.domain.model.resource

/**
 * Photo model
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class Photo(
    val id: Int,
    val placeId: Int,
    val url: String,
    val description: String,
    val uploadDate: Long
)
