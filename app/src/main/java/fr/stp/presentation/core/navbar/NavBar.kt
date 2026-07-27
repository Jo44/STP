package fr.stp.presentation.core.navbar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import fr.stp.R
import fr.stp.presentation.style.DarkTransparent
import fr.stp.presentation.style.LightGrey

/**
 * Navigation bar
 *
 * @param currentRoute String
 * @param isLandscape Boolean
 * @param onNavigateToAroundMe () -> Unit
 * @param onNavigateToCollection () -> Unit
 * @param onNavigateToCommunity () -> Unit
 * @param onNavigateToProfile () -> Unit
 * @param modifier Modifier
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun NavBar(
    currentRoute: String,
    isLandscape: Boolean,
    onNavigateToAroundMe: () -> Unit,
    onNavigateToCollection: () -> Unit,
    onNavigateToCommunity: () -> Unit,
    onNavigateToProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Based on the device orientation
    if (isLandscape) {
        // Landscape layout
        Box(
            modifier = modifier
                .fillMaxHeight()
                .background(DarkTransparent)
        ) {
            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceAround,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Around Me tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_around_me),
                    contentDescription = "Around Me",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToAroundMe() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Collection tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_collection),
                    contentDescription = "Collection",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToCollection() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Community tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_community),
                    contentDescription = "Community",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToCommunity() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Profile tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_profile),
                    contentDescription = "Profil",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToProfile() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
            }
            // Separator
            VerticalDivider(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .fillMaxHeight(),
                color = LightGrey,
                thickness = 3.dp
            )
        }
    } else {
        // Portrait layout
        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(DarkTransparent)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Around Me tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_around_me),
                    contentDescription = "Around Me",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToAroundMe() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Collection tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_collection),
                    contentDescription = "Collection",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToCollection() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Community tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_community),
                    contentDescription = "Community",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToCommunity() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
                // Profile tab icon
                Image(
                    painter = painterResource(R.drawable.navbar_profile),
                    contentDescription = "Profil",
                    modifier = Modifier
                        .weight(0.15f)
                        .padding(5.dp)
                        .clickable { onNavigateToProfile() }
                )
                // Spacer
                Spacer(modifier = Modifier.weight(0.08f))
            }
            // Separator
            HorizontalDivider(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth(),
                color = LightGrey,
                thickness = 3.dp
            )
        }
    }
}
