package takagi.ru.monica.github.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubHighlightedCardColor

/** Shared tactile M3E reading surface for collections on both providers. Apply before clickable. */
@Composable
fun Modifier.githubCollectionSurface(highlighted: Boolean = false): Modifier {
    val shape = RoundedCornerShape(20.dp)
    return padding(vertical = 3.dp)
        .clip(shape)
        .background(if (highlighted) githubHighlightedCardColor() else githubCardColor())
        .border(githubCardBorder(highlighted), shape)
}

@Composable
fun Modifier.githubCollectionPadding(vertical: Dp = 15.dp): Modifier = padding(
    horizontal = 16.dp,
    vertical = vertical
)

/** Cards are separated by spacing and hairline borders in M3E; divider is a no-op. */
@Composable
fun GithubCollectionDivider(modifier: Modifier = Modifier) = Unit
