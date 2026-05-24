package fr.stp.data.model.dto.resource

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Place DTO
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class PlaceDTO(
    var id: Int,
    var latitude: Double,
    var longitude: Double,
    var owner: String,
    var visibility: Boolean,
    var category: EntityCategory,
    var type: EntityType,
    var rating: Float,
    var title: String,
    var description: String,
    var openingHours: String,
    var creationDate: Long,
    var lastUpdate: Long,
    var comments: List<CommentDTO>,
    var photos: List<PhotoDTO>
)
