package fr.stp.domain.model.resource

/**
 * Comment model
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class Comment(
    val id: Int,
    val owner: String,
    val rating: Float,
    val message: String,
    val creationDate: Long
)
