package fr.stp.presentation.preview

import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.model.resource.Photo
import fr.stp.presentation.model.place.PlaceLite
import fr.stp.presentation.model.place.PlaceSummary

/**
 * Preview mocks
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */

////////////////////////////////////////////////////////////////////////////////////////////////
/////                                       PLACE                                          /////
////////////////////////////////////////////////////////////////////////////////////////////////

/**
 * Mock place full (3 comments / 3 photos)
 */
val mockPlaceFull = PlaceLite(
    summary = PlaceSummary(
        id = 1,
        latitude = 48.857261,
        longitude = 2.296069,
        category = EntityCategory.TOURIST,
        type = EntityType.CULTURE
    ),
    rating = 4.7f,
    title = "Eiffel Tower",
    description = "The Eiffel Tower is a lattice tower on the Champ de Mars in Paris, France. It is named after the engineer Gustave Eiffel, whose company designed and built the tower from 1887 to 1889.",
    openingHours = "09:30 - 23:00",
    owner = "Jo44",
    date = "01/06/2026",
    time = "12:00",
    totalComments = 12,
    comments = listOf(
        Comment(1, "Alice the White Magician", 4.3f, "That's incredible !", 1780308150000L),
        Comment(2, "Bob", 3.4f, lorem, 1780503390000L),
        Comment(3, "Charlie_2000", 5f, "Gorgeous !!", 1781250210000L)
    ),
    totalPhotos = 7,
    photos = listOf(
        Photo(1, 1, "https://example.com/photo-01.jpg", "Photo 1", 1780308150000L),
        Photo(2, 1, "https://example.com/photo-02.jpg", "Photo 2", 1780503390000L),
        Photo(3, 1, "https://example.com/photo-03.jpg", "Photo 3", 1781250210000L)
    )
)

/**
 * Mock place with 1 comment
 */
val mockPlaceOneComment = PlaceLite(
    summary = PlaceSummary(
        id = 1,
        latitude = 48.857261,
        longitude = 2.296069,
        category = EntityCategory.TOURIST,
        type = EntityType.CULTURE
    ),
    rating = 4.7f,
    title = "Eiffel Tower",
    description = "The Eiffel Tower is a lattice tower on the Champ de Mars in Paris, France. It is named after the engineer Gustave Eiffel, whose company designed and built the tower from 1887 to 1889.",
    openingHours = "09:30 - 23:00",
    owner = "Jo44",
    date = "01/06/2026",
    time = "12:00",
    totalComments = 1,
    comments = listOf(
        Comment(2, "Alice the White Magician", 3.8f, lorem, 1780503390000L)
    ),
    totalPhotos = 0,
    photos = emptyList()
)

/**
 * Mock place with 1 photo
 */
val mockPlaceOnePhoto = PlaceLite(
    summary = PlaceSummary(
        id = 1,
        latitude = 48.857261,
        longitude = 2.296069,
        category = EntityCategory.TOURIST,
        type = EntityType.CULTURE
    ),
    rating = 4.7f,
    title = "Eiffel Tower",
    description = "The Eiffel Tower is a lattice tower on the Champ de Mars in Paris, France. It is named after the engineer Gustave Eiffel, whose company designed and built the tower from 1887 to 1889.",
    openingHours = "09:30 - 23:00",
    owner = "Jo44",
    date = "01/06/2026",
    time = "12:00",
    totalComments = 0,
    comments = emptyList(),
    totalPhotos = 1,
    photos = listOf(
        Photo(1, 1, "https://example.com/photo-01.jpg", "Photo 1", 1780308150000L)
    )
)

/**
 * Mock place empty (0 comment / 0 photo)
 */
val mockPlaceEmpty = PlaceLite(
    summary = PlaceSummary(
        id = 1,
        latitude = 48.857261,
        longitude = 2.296069,
        category = EntityCategory.TOURIST,
        type = EntityType.CULTURE
    ),
    rating = 4.7f,
    title = "Eiffel Tower",
    description = "The Eiffel Tower is a lattice tower on the Champ de Mars in Paris, France. It is named after the engineer Gustave Eiffel, whose company designed and built the tower from 1887 to 1889.",
    openingHours = "09:30 - 23:00",
    owner = "Jo44",
    date = "01/06/2026",
    time = "12:00",
    totalComments = 0,
    comments = emptyList(),
    totalPhotos = 0,
    photos = emptyList()
)

////////////////////////////////////////////////////////////////////////////////////////////////
/////                                     PLACELIST                                        /////
////////////////////////////////////////////////////////////////////////////////////////////////

// TODO : mocks placelist

////////////////////////////////////////////////////////////////////////////////////////////////
/////                                   MISCELLANEOUS                                      /////
////////////////////////////////////////////////////////////////////////////////////////////////

/**
 * Lorem Ipsum
 */
const val lorem: String =
    "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum."
