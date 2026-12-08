package takagi.ru.monica.github.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.github.design.LocalDesignStyle
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubHighlightedCardColor

/** Shared tactile reading surface for collections on both providers. Apply before clickable. */
@Composable
fun Modifier.githubCollectionSurface(highlighted: Boolean = false): Modifier {
    if (LocalDesignStyle.current != DesignStyle.MATERIAL) return this
    val shape = RoundedCornerShape(20.dp)
    val border = githubCardBorder(highlighted)
    return padding(vertical = 3.dp)
        .clip(shape)
        .background(if (highlighted) githubHighlightedCardColor() else githubCardColor())
        .then(if (border != null) Modifier.border(border, shape) else Modifier)
}

@Composable
fun Modifier.githubCollectionPadding(vertical: Dp = 15.dp): Modifier = padding(
    horizontal = if (LocalDesignStyle.current == DesignStyle.MATERIAL) 16.dp else 0.dp,
    vertical = vertical
)

@Composable
fun GithubCollectionDivider(modifier: Modifier = Modifier) {
    if (LocalDesignStyle.current != DesignStyle.MATERIAL) {
        HorizontalDivider(modifier, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
    }
}
