package proton.android.pass.composecomponents.impl.container

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme

@Stable
fun Modifier.roundedContainerNorm() = composed {
    val scheme = MaterialTheme.colorScheme
    roundedContainer(
        backgroundColor = scheme.surfaceContainerLow,
        borderColor = scheme.outlineVariant.copy(alpha = 0.25f)
    )
}

@Stable
fun Modifier.roundedContainerStrong() = composed {
    val scheme = MaterialTheme.colorScheme
    roundedContainer(
        backgroundColor = scheme.surfaceContainer,
        borderColor = scheme.outlineVariant.copy(alpha = 0.35f)
    )
}

@Stable
fun Modifier.roundedContainer(backgroundColor: Color, borderColor: Color) = composed {
    clip(PassTheme.shapes.containerInputShape)
        .background(backgroundColor)
        .border(
            width = 0.75.dp,
            color = borderColor,
            shape = PassTheme.shapes.containerInputShape
        )
}
