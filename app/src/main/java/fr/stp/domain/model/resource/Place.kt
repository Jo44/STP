package fr.stp.domain.model.resource

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Place model
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class Place(
    val id: Int,
    val latitude: Double,
    val longitude: Double,
    val owner: String,
    val visibility: Boolean,
    val category: EntityCategory,
    val type: EntityType,
    val totalComments: Int,
    val rating: Float,
    val totalPhotos: Int,
    val title: String,
    val description: String,
    val openingHours: String,
    val creationDate: Long,
    val lastUpdate: Long,
    val comments: List<Comment>,
    val photos: List<Photo>
)
