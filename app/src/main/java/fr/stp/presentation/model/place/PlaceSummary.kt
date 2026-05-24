package fr.stp.presentation.model.place

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Place summary
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class PlaceSummary(
    val id: Int,
    val latitude: Double,
    val longitude: Double,
    val category: EntityCategory,
    val type: EntityType
)
