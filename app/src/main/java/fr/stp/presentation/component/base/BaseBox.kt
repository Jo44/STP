package fr.stp.presentation.component.base

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.stp.presentation.style.DarkTransparent
import fr.stp.presentation.style.LightGrey

/**
 * Base box
 *
 * @param modifier Modifier
 * @param onClick (() -> Unit)?
 * @param content @Composable () -> Unit
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun BaseBox(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    // Card
    CustomCard(
        modifier = modifier.then(
            if (onClick != null) Modifier.clickable { onClick() } else Modifier
        ),
        colors = CardDefaults.cardColors(
            containerColor = DarkTransparent,
            contentColor = MaterialTheme.colorScheme.primary,
            disabledContainerColor = DarkTransparent,
            disabledContentColor = MaterialTheme.colorScheme.primary
        ),
        border = BorderStroke(1.dp, LightGrey)
    ) {
        // Box
        Box(modifier = Modifier.fillMaxSize()) {
            content()
        }
    }
}
