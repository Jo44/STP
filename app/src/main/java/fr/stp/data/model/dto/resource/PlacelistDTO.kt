package fr.stp.data.model.dto.resource

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Placelist DTO
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class PlacelistDTO(
    var id: Int,
    var owner: String,
    var visibility: Boolean,
    var category: EntityCategory,
    var type: EntityType,
    var totalComments: Int,
    var rating: Float,
    var totalPlaces: Int,
    var title: String,
    var description: String,
    var creationDate: Long,
    var lastUpdate: Long,
    var places: List<PlaceDTO>,
    var comments: List<CommentDTO>
)
