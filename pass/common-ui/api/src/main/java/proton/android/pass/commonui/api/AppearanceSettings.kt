package proton.android.pass.commonui.api

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class NavBarStyle(val storageKey: String) {
    EXPRESSIVE("expressive"),
    DEFAULT_MD3("default_md3");

    companion object {
        fun fromKey(key: String?): NavBarStyle =
            entries.firstOrNull { it.storageKey == key } ?: EXPRESSIVE
    }
}

@Immutable
data class AppearanceConfig(
    val navBarStyle: NavBarStyle = NavBarStyle.EXPRESSIVE,
    val pastelMenuIcons: Boolean = true
)

object AppearanceStore {
    private const val PREFS_NAME = "positron_appearance"
    private const val KEY_NAV_BAR = "nav_bar_style"
    private const val KEY_PASTEL_ICONS = "pastel_menu_icons"

    @Volatile
    private var prefs: SharedPreferences? = null

    private val _config = MutableStateFlow(AppearanceConfig())
    val config: StateFlow<AppearanceConfig> = _config.asStateFlow()

    fun init(context: Context) {
        if (prefs != null) return
        synchronized(this) {
            if (prefs != null) return
            val sp = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            prefs = sp
            _config.value = AppearanceConfig(
                navBarStyle = NavBarStyle.fromKey(sp.getString(KEY_NAV_BAR, null)),
                pastelMenuIcons = sp.getBoolean(KEY_PASTEL_ICONS, true)
            )
        }
    }

    fun setNavBarStyle(style: NavBarStyle) {
        _config.value = _config.value.copy(navBarStyle = style)
        prefs?.edit()?.putString(KEY_NAV_BAR, style.storageKey)?.apply()
    }

    fun setPastelMenuIcons(enabled: Boolean) {
        _config.value = _config.value.copy(pastelMenuIcons = enabled)
        prefs?.edit()?.putBoolean(KEY_PASTEL_ICONS, enabled)?.apply()
    }
}

val LocalAppearanceConfig = staticCompositionLocalOf { AppearanceConfig() }
