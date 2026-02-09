package com.walhalla.theme.lib

import androidx.compose.runtime.*

public val LocalThemePrefs: ProvidableCompositionLocal<ThemePrefs> = staticCompositionLocalOf {
    error("CompositionLocal LocalThemePrefs not present")
}

public abstract class ThemePrefs(
    public val preferenceHelper: PreferenceHelper,
) {
    public val darkThemeState: MutableState<ThemeEnum> = mutableStateOf(preferenceHelper.themeEnum)
}