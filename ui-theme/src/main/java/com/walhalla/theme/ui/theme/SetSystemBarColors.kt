package com.walhalla.theme.ui.theme

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
fun SetSystemBarColors(isDark: Boolean) {//Actual android
    val view = LocalView.current
    if (!view.isInEditMode) {
        val window = (view.context as Activity).window
//        SideEffect {

//            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
//                !isDarkTheme
//            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars =
//                !isDarkTheme
//        }
        LaunchedEffect(isDark) {
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !isDark
            controller.isAppearanceLightNavigationBars = !isDark
        }
    }
}