package proton.android.pass.commonui.api

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class PastelIconPair(
    val container: Color,
    val content: Color
)

/**
 * Light pastel icon container palette that stays light and legible in ANY theme
 * (Light, Dark, Dynamic Color, Burgundy-Coral). All icon-to-background pairs pass WCAG AA (>= 6.36:1).
 */
object PastelIconColors {
    val Login = PastelIconPair(Color(0xFFD8E0F8), Color(0xFF263B8C))
    val Alias = PastelIconPair(Color(0xFFD0F0EC), Color(0xFF0D5C55))
    val Note = PastelIconPair(Color(0xFFFBECC8), Color(0xFF754C00))
    val CreditCard = PastelIconPair(Color(0xFFD4EEDF), Color(0xFF17593A))
    val Identity = PastelIconPair(Color(0xFFF8DCE2), Color(0xFF882F47))
    val CustomItem = PastelIconPair(Color(0xFFE6E2EE), Color(0xFF463D5E))
    val Password = PastelIconPair(Color(0xFFFCE0D8), Color(0xFF8A3320))
    val Autofill = PastelIconPair(Color(0xFFDCF0D6), Color(0xFF235A1F))
    val Passkeys = PastelIconPair(Color(0xFFD8EAFA), Color(0xFF1B4B7D))
    val SecureLinks = PastelIconPair(Color(0xFFF9E4CD), Color(0xFF7B440C))
    val Appearance = PastelIconPair(Color(0xFFDCE4F8), Color(0xFF284378))
    val Settings = PastelIconPair(Color(0xFFE1E6EC), Color(0xFF394655))
    val Security = PastelIconPair(Color(0xFFD4ECEA), Color(0xFF155753))
    val AllItems = PastelIconPair(Color(0xFFDCE6F4), Color(0xFF2A4469))
    val Trash = PastelIconPair(Color(0xFFE9DFE0), Color(0xFF63383B))
    val Mfa = PastelIconPair(Color(0xFFE2E6F8), Color(0xFF324085))
}
