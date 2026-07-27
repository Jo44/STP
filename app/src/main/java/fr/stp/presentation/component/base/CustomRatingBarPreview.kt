package fr.stp.presentation.component.base

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.stp.presentation.preview.ComponentPreview
import fr.stp.presentation.style.AppTheme

/**
 * Custom rating bar preview
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@ComponentPreview
@Composable
fun CustomRatingBar_Preview() {
    AppTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            // 3.7 rounded to 3.5
            CustomRatingBar(rating = 3.7f)
            // 0.2 rounded to 0.0
            CustomRatingBar(rating = 0.2f, modifier = Modifier.padding(top = 8.dp))
            // 1.8 rounded to 2.0
            CustomRatingBar(rating = 1.8f, modifier = Modifier.padding(top = 8.dp))
            // 5.0
            CustomRatingBar(rating = 5.0f, modifier = Modifier.padding(top = 8.dp))
            // 0.5
            CustomRatingBar(rating = 0.5f, modifier = Modifier.padding(top = 8.dp))
        }
    }
}
