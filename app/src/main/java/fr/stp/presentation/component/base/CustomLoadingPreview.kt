package fr.stp.presentation.component.base

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.stp.presentation.style.AppTheme
import fr.stp.presentation.style.LighterGrey

/**
 * Custom loading preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Preview(widthDp = 200, heightDp = 200)
@Composable
fun CustomLoading_Preview() {
    AppTheme {
        CustomLoading(
            modifier = Modifier
                .size(50.dp),
            color = LighterGrey,
            strokeWidth = 10
        )
    }
}
