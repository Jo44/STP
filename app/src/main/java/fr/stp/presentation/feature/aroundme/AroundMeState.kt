package fr.stp.presentation.feature.aroundme

import fr.stp.presentation.model.comment.CommentFull
import fr.stp.presentation.model.photo.PhotoFull
import fr.stp.presentation.model.place.PlaceLite
import fr.stp.presentation.model.place.PlaceSummary

/**
 * Around Me state
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
data class AroundMeState(
    // TODO : clean
    val mode: AroundMeDisplayMode = AroundMeDisplayMode.EXPLORE,
    val markers: List<PlaceSummary> = emptyList(),
    val selectedPlaceLite: PlaceLite? = null,
    val fullComments: List<CommentFull>? = null,
    val fullPhotos: List<PhotoFull>? = null,
    val isLoadingMap: Boolean = false,
    val isLoadingPlace: Boolean = false,
    val isLoadingComments: Boolean = false,
    val isLoadingPhotos: Boolean = false,
    val error: String? = null,
    val message: String? = null,
    val navigateToLogIn: Boolean = false
)
