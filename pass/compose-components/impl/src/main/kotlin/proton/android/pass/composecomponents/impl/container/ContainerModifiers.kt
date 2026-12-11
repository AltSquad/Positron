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
        borderColor = Color.Transparent
    )
}

@Stable
fun Modifier.roundedContainerStrong() = composed {
    val scheme = MaterialTheme.colorScheme
    roundedContainer(
        backgroundColor = scheme.surfaceContainer,
        borderColor = Color.Transparent
    )
}

@Stable
fun Modifier.roundedContainer(backgroundColor: Color, borderColor: Color) = composed {
    val shape = PassTheme.shapes.containerInputShape
    clip(shape)
        .background(backgroundColor)
        .then(
            if (borderColor != Color.Transparent) {
                Modifier.border(
                    width = 1.dp,
                    color = borderColor,
                    shape = shape
                )
            } else {
                Modifier
            }
        )
}
