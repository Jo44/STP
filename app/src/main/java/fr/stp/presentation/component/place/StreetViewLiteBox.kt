package fr.stp.presentation.component.place

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Streetview
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.StreetViewPanoramaOptions
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.streetview.StreetView
import com.google.maps.android.compose.streetview.rememberStreetViewCameraPositionState
import com.google.maps.android.ktx.MapsExperimentalFeature
import fr.stp.presentation.model.place.PlaceLite
import fr.stp.presentation.style.DarkTransparent

/**
 * Street View lite box
 *
 * @param placeLite PlaceLite
 * @param modifier Modifier
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@OptIn(MapsExperimentalFeature::class)
@Composable
fun StreetViewLiteBox(
    placeLite: PlaceLite,
    modifier: Modifier = Modifier
) {
    // Placeholder (for IDE)
    if (LocalInspectionMode.current) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(DarkTransparent),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Streetview,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    // TODO
                    text = "TODO",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    } else {
        // Place position
        val placePos = LatLng(placeLite.summary.latitude, placeLite.summary.longitude)
        // Camera position
        val cameraPositionState = rememberStreetViewCameraPositionState()
        // Street View
        StreetView(
            modifier = modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            streetViewPanoramaOptionsFactory = {
                StreetViewPanoramaOptions().position(placePos)
            },
            isPanningGesturesEnabled = false,
            isZoomGesturesEnabled = false,
            isUserNavigationEnabled = false,
            isStreetNamesEnabled = true
        )
    }
}
