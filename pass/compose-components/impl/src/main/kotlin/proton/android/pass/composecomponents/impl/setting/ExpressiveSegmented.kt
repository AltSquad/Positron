package proton.android.pass.composecomponents.impl.setting

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object ExpressiveSegmentedDefaults {
    val OuterRadius: Dp = 24.dp
    val InnerRadius: Dp = 4.dp
    val Gap: Dp = 2.dp

    fun itemShape(index: Int, count: Int): RoundedCornerShape = when {
        count <= 1 -> RoundedCornerShape(OuterRadius)
        index == 0 -> RoundedCornerShape(
            topStart = OuterRadius,
            topEnd = OuterRadius,
            bottomStart = InnerRadius,
            bottomEnd = InnerRadius
        )
        index == count - 1 -> RoundedCornerShape(
            topStart = InnerRadius,
            topEnd = InnerRadius,
            bottomStart = OuterRadius,
            bottomEnd = OuterRadius
        )
        else -> RoundedCornerShape(InnerRadius)
    }
}

@Composable
fun ExpressiveSectionTitle(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier.padding(start = 16.dp, bottom = 8.dp),
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun ExpressiveRowContainer(
    index: Int,
    count: Int,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    content: @Composable () -> Unit
) {
    val shape = ExpressiveSegmentedDefaults.itemShape(index, count)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(containerColor)
    ) {
        content()
    }
}

@Composable
fun ExpressiveSettingGroup(
    modifier: Modifier = Modifier,
    items: List<@Composable () -> Unit>,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow
) {
    if (items.isEmpty()) return
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(ExpressiveSegmentedDefaults.Gap)
    ) {
        items.forEachIndexed { index, itemContent ->
            ExpressiveRowContainer(
                index = index,
                count = items.size,
                containerColor = containerColor,
                content = itemContent
            )
        }
    }
}
