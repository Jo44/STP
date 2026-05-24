package fr.stp.presentation.component.place

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.service.GlobalTools
import fr.stp.presentation.component.base.BaseBox
import fr.stp.presentation.model.place.PlaceLite
import fr.stp.presentation.model.place.PlaceSummary
import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme

/**
 * Details lite content preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@ComponentPreview
@Composable
fun DetailsLiteContent_Preview() {

    // Mock place
    val mockPlace = PlaceLite(
        summary = PlaceSummary(
            id = 1,
            latitude = 48.8566,
            longitude = 2.3522,
            category = EntityCategory.USER,
            type = EntityType.CULTURE
        ),
        rating = 4.5f,
        title = "Amazing place",
        description = "A magnificent historic square located in the heart of Paris, offering breathtaking views of the monuments.",
        openingHours = "09:00 - 18:00",
        owner = "Jo44",
        date = GlobalTools.getDate(1779522128000L),
        time = GlobalTools.getTime(1779522128000L),
        comments = emptyList(),
        photos = emptyList()
    )

    // Preview
    AppTheme {
        BaseBox(
            modifier = Modifier
                .size(width = 300.dp, height = 150.dp)
                .padding(16.dp),
            onClick = { }
        ) {
            DetailsLiteContent(placeLite = mockPlace)
        }
    }
}
