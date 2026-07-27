package fr.stp.presentation.component.place

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import fr.stp.R
import fr.stp.presentation.model.place.PlaceLite
import fr.stp.presentation.style.DarkTransparent

/**
 * Map lite box
 *
 * @param placeLite PlaceLite
 * @param modifier Modifier
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun MapLiteBox(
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
            Image(
                painter = painterResource(R.drawable.preview_map),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    } else {
        // Place position
        val placePos = LatLng(placeLite.summary.latitude, placeLite.summary.longitude)
        // Camera position
        val cameraPositionState = rememberCameraPositionState {
            position = CameraPosition.fromLatLngZoom(placePos, 15f)
        }
        // Google map
        GoogleMap(
            modifier = modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = MapProperties(),
            uiSettings = MapUiSettings(
                zoomControlsEnabled = false,
                mapToolbarEnabled = false,
                myLocationButtonEnabled = false
            )
        ) {
            // Marker
            Marker(
                state = remember { MarkerState(position = placePos) }
            )
        }
    }
}
