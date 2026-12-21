package proton.android.pass.composecomponents.impl.setting

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.LocalAppearanceConfig
import proton.android.pass.commonui.api.PastelIconPair

@Composable
fun PastelMenuIcon(
    @DrawableRes iconRes: Int,
    colors: PastelIconPair,
    modifier: Modifier = Modifier,
    contentDescription: String? = null
) {
    val pastelEnabled = LocalAppearanceConfig.current.pastelMenuIcons
    if (pastelEnabled) {
        Box(
            modifier = modifier
                .padding(end = 14.dp)
                .size(38.dp)
                .clip(CircleShape)
                .background(colors.container),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription,
                tint = colors.content,
                modifier = Modifier.size(20.dp)
            )
        }
    } else {
        Box(
            modifier = modifier.padding(end = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
fun PastelMenuIcon(
    @DrawableRes iconRes: Int,
    tint: Color,
    modifier: Modifier = Modifier,
    contentDescription: String? = null
) {
    val container = tint.copy(alpha = 0.22f).compositeOver(Color(0xFFFFFFFF))
    val content = tint.copy(alpha = 0.85f).compositeOver(Color(0xFF1A1C1E))
    PastelMenuIcon(
        iconRes = iconRes,
        colors = PastelIconPair(container = container, content = content),
        modifier = modifier,
        contentDescription = contentDescription
    )
}
