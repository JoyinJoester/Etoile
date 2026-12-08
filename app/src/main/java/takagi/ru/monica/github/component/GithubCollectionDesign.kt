package takagi.ru.monica.github.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubHighlightedCardColor

/** Borderless Material 3 Expressive tonal collection card surface. */
fun Modifier.githubCollectionSurface(highlighted: Boolean = false): Modifier = composed {
    val shape = RoundedCornerShape(20.dp)
    padding(vertical = 4.dp)
        .clip(shape)
        .background(if (highlighted) githubHighlightedCardColor() else githubCardColor())
}

fun Modifier.githubCollectionPadding(vertical: Dp = 14.dp): Modifier =
    padding(horizontal = 16.dp, vertical = vertical)

@Composable
fun GithubCollectionDivider(modifier: Modifier = Modifier) = Unit
