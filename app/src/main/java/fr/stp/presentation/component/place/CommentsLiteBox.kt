package fr.stp.presentation.component.place

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import fr.stp.R
import fr.stp.domain.model.resource.Comment
import fr.stp.domain.service.GlobalTools
import fr.stp.presentation.component.base.CustomRatingBar
import fr.stp.presentation.component.base.DashedDivider
import fr.stp.presentation.model.place.PlaceLite
import fr.stp.presentation.style.LightGrey

/**
 * Comments lite box
 *
 * @param placeLite PlaceLite
 * @param modifier Modifier
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun CommentsLiteBox(
    placeLite: PlaceLite,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Title
            Text(
                text = stringResource(
                    id = if (placeLite.totalComments > 1) R.string.comments_title else R.string.comments_title_single
                ),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            // Total
            Text(
                text = "(${placeLite.totalComments})",
                style = MaterialTheme.typography.bodySmall,
                color = LightGrey
            )
            Spacer(modifier = Modifier.weight(1f))
            // Add button
            IconButton(
                onClick = { /* TODO: Open add comment or full view */ },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        // Horizontal divider
        HorizontalDivider(color = LightGrey, thickness = 1.dp)
        if (placeLite.comments.isEmpty()) {
            // Empty state
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.comments_empty),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        } else {
            // Comment items (max 3)
            Column(modifier = Modifier.fillMaxSize()) {
                for (i in 0 until 3) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                    ) {
                        if (i < placeLite.comments.size) {
                            CommentItem(comment = placeLite.comments[i])
                        }
                    }
                    // Horizontal dashed divider
                    if (i < 2 && i < placeLite.comments.size) {
                        DashedDivider(
                            modifier = Modifier.padding(horizontal = 8.dp),
                            isVertical = false,
                            color = LightGrey
                        )
                    }
                }
            }
        }
    }
}

/**
 * Comment item
 *
 * @param comment Comment
 */
@Composable
private fun CommentItem(comment: Comment) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.Center
    ) {
        // Header
        ConstraintLayout(
            modifier = Modifier.fillMaxWidth()
        ) {
            // References
            val (ownerRef, dateRef, ratingRef) = createRefs()
            // Owner
            Text(
                text = comment.owner,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = LightGrey,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.constrainAs(ownerRef) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    end.linkTo(dateRef.start, margin = 8.dp)
                    width = Dimension.fillToConstraints
                }
            )
            // Date
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.constrainAs(dateRef) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                }
            ) {
                val textSize: TextUnit = 10.sp
                // On
                Text(
                    text = stringResource(R.string.comments_on),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = textSize),
                    color = LightGrey
                )
                Spacer(modifier = Modifier.width(2.dp))
                // Date
                Text(
                    text = GlobalTools.getDate(comment.creationDate),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = textSize),
                    color = LightGrey
                )
                Spacer(modifier = Modifier.width(2.dp))
                // At
                Text(
                    text = stringResource(R.string.comments_at),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = textSize),
                    color = LightGrey
                )
                Spacer(modifier = Modifier.width(2.dp))
                // Time
                Text(
                    text = GlobalTools.getTime(comment.creationDate),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = textSize),
                    color = LightGrey
                )
            }
            // Rating
            Box(
                modifier = Modifier.constrainAs(ratingRef) {
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    start.linkTo(dateRef.end, margin = 48.dp)
                    width = Dimension.preferredWrapContent
                }
            ) {
                CustomRatingBar(
                    rating = comment.rating,
                    starSize = 12.dp
                )
            }
        }
        // Message
        Text(
            text = comment.message,
            style = MaterialTheme.typography.bodySmall.copy(lineHeight = 12.sp),
            fontStyle = FontStyle.Italic,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        )
    }
}
