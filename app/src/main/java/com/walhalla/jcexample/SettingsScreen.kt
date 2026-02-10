package com.walhalla.jcexample

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.InvertColors
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.BrightnessMedium
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.edit
import com.walhalla.theme.R

import com.walhalla.theme.lib.PreferableMaterialTheme.themePrefs
import com.walhalla.theme.ui.theme.LocalDynamicTheme
import com.walhalla.theme.ui.theme.LocalContrastLevel
import com.walhalla.theme.ui.theme.ContrastLevel
import com.walhalla.theme.components.*

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun SettingsScreen(onBack: () -> Unit = {}, actions: @Composable RowScope.() -> Unit = {}) {
    val currentThemePrefs = themePrefs
    var showDialog by remember { mutableStateOf(false) }
    var dynamicThemeDialog by remember { mutableStateOf(false) }
    var contrastDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val dynamicThemeEnabled = LocalDynamicTheme.current
    val contrastLevel = LocalContrastLevel.current

    val isAtLeastS = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val contrastEnabled = !isAtLeastS || !dynamicThemeEnabled.value

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { SettingsTopAppBar(onBack, actions) },

        ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(it)
        ) {
            PreferenceCategory(title = stringResource(R.string.theme))

            SettingsItem(
                title = stringResource(R.string.choose_theme),
                icon = Icons.Default.InvertColors,
                description = stringResource(currentThemePrefs.darkThemeState.value.stringRes),
                onClick = { showDialog = true }, showDivider = true
            )
            
            if (isAtLeastS) {
                SettingsItem(
                    icon = Icons.Default.AutoFixHigh,
                    title = stringResource(R.string.dynamic_theme),
                    description = if (dynamicThemeEnabled.value) {
                        stringResource(R.string.dynamic_theme_enabled)
                    } else stringResource(R.string.dynamic_theme_disabled),
                    onClick = { dynamicThemeDialog = true },
                    showDivider = true
                )
            }

            SettingsItem(
                icon = Icons.Default.BrightnessMedium,
                title = stringResource(R.string.contrast),
                description = if (contrastEnabled) {
                    when (contrastLevel.value) {
                        ContrastLevel.Normal -> stringResource(R.string.contrast_normal)
                        ContrastLevel.Medium -> stringResource(R.string.contrast_medium)
                        ContrastLevel.High -> stringResource(R.string.contrast_high)
                        ContrastLevel.System -> stringResource(R.string.contrast_system)
                    }
                } else stringResource(R.string.contrast_unavailable),
                enabled = contrastEnabled,
                onClick = { contrastDialog = true }
            )

//            SettingsItem(
//                title = stringResource(R.string.notifications),
//                description = stringResource(R.string.notifications_summary),
//                icon = Icons.Default.Notifications,
//                onClick = { }
//            )
        }
    }

    if (showDialog) {
        ThemeSelectionDialog(
            currentTheme = currentThemePrefs.darkThemeState.value,
            onDismiss = { showDialog = false },
            onSelect = { selectedTheme ->
                currentThemePrefs.darkThemeState.value = selectedTheme
                currentThemePrefs.preferenceHelper.themeEnum = selectedTheme
                showDialog = false
            }
        )
    }

    if (contrastDialog) {
        ContrastDialog(
            currentLevel = contrastLevel.value,
            onDismiss = { contrastDialog = false },
            onSelect = { level ->
                contrastLevel.value = level
                context.getSharedPreferences("theme_prefs", Context.MODE_PRIVATE).edit {
                    putString("contrast_level", level.name)
                }
                contrastDialog = false
            }
        )
    }

    if (dynamicThemeDialog) {
        DynamicThemeDialog(
            onDismiss = { dynamicThemeDialog = false },
            onToggle = { enabled ->
                dynamicThemeEnabled.value = enabled
                context.getSharedPreferences("theme_prefs", Context.MODE_PRIVATE).edit {
                    putBoolean("dynamic_theme", enabled)
                }
            },
            dynamicThemeEnabled = dynamicThemeEnabled.value
        )
    }
}
