package fr.stp.presentation.component.place

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.presentation.model.place.PlaceLite
import fr.stp.presentation.style.Yellow
import java.util.Locale

/**
 * Details lite content
 *
 * @param placeLite PlaceLite
 * @param modifier Modifier
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun DetailsLiteContent(
    placeLite: PlaceLite,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Category
            Icon(
                imageVector = getCategoryIcon(placeLite.summary.category),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = placeLite.summary.category.name,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(12.dp))
            // Type
            Icon(
                imageVector = getTypeIcon(placeLite.summary.type),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = placeLite.summary.type.name,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(12.dp))
            // Rating
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = Yellow,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = String.format(Locale.FRANCE, "%.1f", placeLite.rating),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        // Title
        Text(
            text = placeLite.title,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Description
        Text(
            text = placeLite.description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 5,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Opening Hours
        Text(
            text = placeLite.openingHours,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        // Footer
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Created by
            Text(
                text = "Created by",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            // Owner
            Text(
                text = placeLite.owner,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            // On
            Text(
                text = "on",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            // Date
            Text(
                text = placeLite.date,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            // At
            Text(
                text = "at",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            // Time
            Text(
                text = placeLite.time,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

/**
 * Get category icon
 *
 * @param category EntityCategory
 * @return ImageVector
 */
@Composable
private fun getCategoryIcon(category: EntityCategory): ImageVector {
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
@Composable
private fun getTypeIcon(type: EntityType): ImageVector {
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
