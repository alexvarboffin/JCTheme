package com.walhalla.theme

import android.content.Context
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.core.content.edit

class AppPrefs(context: Context) {
    private val sharedPrefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    private val _dynamicThemeEnabled = mutableStateOf(sharedPrefs.getBoolean("dynamic_theme", true))
    val dynamicThemeEnabled: State<Boolean> = _dynamicThemeEnabled

    fun setDynamicThemeEnabled(enabled: Boolean) {
        _dynamicThemeEnabled.value = enabled
        sharedPrefs.edit { putBoolean("dynamic_theme", enabled) }
    }
}

val LocalAppPrefs = staticCompositionLocalOf<AppPrefs> {
    error("No AppPrefs provided")
}
