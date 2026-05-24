package fr.stp.presentation.model.comment

/**
 * Comment full
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class CommentFull(
    val id: Int,
    val owner: String,
    val rating: Float,
    val message: String,
    val date: Long
)
