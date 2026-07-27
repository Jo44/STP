package fr.stp.domain.model.resource

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Placelist model
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class Placelist(
    val id: Int,
    val owner: String,
    val visibility: Boolean,
    val category: EntityCategory,
    val type: EntityType,
    val totalComments: Int,
    val rating: Float,
    val totalPlaces: Int,
    val title: String,
    val description: String,
    val creationDate: Long,
    val lastUpdate: Long,
    val places: List<Place>,
    val comments: List<Comment>
)
