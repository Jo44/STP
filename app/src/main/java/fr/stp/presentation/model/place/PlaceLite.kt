package fr.stp.presentation.model.place

import fr.stp.domain.model.resource.Comment
import fr.stp.domain.model.resource.Photo

/**
 * Place lite
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class PlaceLite(
    val summary: PlaceSummary,
    val totalComments: Int,
    val rating: Float,
    val totalPhotos: Int,
    val title: String,
    val description: String,
    val openingHours: String,
    val owner: String,
    val date: String,
    val time: String,
    val comments: List<Comment>,
    val photos: List<Photo>
)
