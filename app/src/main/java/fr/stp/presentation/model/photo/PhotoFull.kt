package fr.stp.presentation.model.photo

/**
 * Photo full
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class PhotoFull(
    val id: Int,
    val url: String,
    val description: String,
    val date: Long
)
