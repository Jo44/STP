package fr.stp.presentation.core

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LocalDining
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.SportsBasketball
import androidx.compose.ui.graphics.vector.ImageVector
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType

/**
 * Presentation tools
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
object PresentationTools {

    /**
     * Get category icon
     *
     * @param category EntityCategory
     * @return ImageVector
     */
    fun getCategoryIcon(category: EntityCategory): ImageVector {
        return when (category) {
            EntityCategory.ALL -> Icons.Default.AllInclusive
            EntityCategory.TOURIST -> Icons.Default.AccountBalance
            EntityCategory.USER -> Icons.Default.Person
        }
    }

    /**
     * Get type icon
     *
     * @param type EntityType
     * @return ImageVector
     */
    fun getTypeIcon(type: EntityType): ImageVector {
        return when (type) {
            EntityType.ALL -> Icons.Default.AllInclusive
            EntityType.CHILL -> Icons.Default.SelfImprovement
            EntityType.CULTURE -> Icons.Default.Museum
            EntityType.DRINK -> Icons.Default.LocalBar
            EntityType.EAT -> Icons.Default.LocalDining
            EntityType.FAMILY -> Icons.Default.FamilyRestroom
            EntityType.NATURE -> Icons.Default.Forest
            EntityType.SPORT -> Icons.Default.SportsBasketball
        }
    }
}
