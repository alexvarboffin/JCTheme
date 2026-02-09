package com.walhalla.theme.lib

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

public interface PreferenceHelper {
    public var themeEnum: ThemeEnum
    public fun clear()
}

internal const val THEME_KEY: String = "theme_key"

@Composable
public fun rememberPreferenceHelper(): PreferenceHelper {
    val helper = obtainPreferenceHelper()
    return remember { helper }
}
