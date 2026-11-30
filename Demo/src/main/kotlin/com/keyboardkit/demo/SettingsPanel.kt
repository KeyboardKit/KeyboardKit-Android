package com.keyboardkit.demo

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.keyboardkit.accessibility.KeyboardAccessibilitySettings
import com.keyboardkit.dictation.rememberIsDictationAuthorized
import com.keyboardkit.dictation.requestDictationAuthorization
import com.keyboardkit.settings.shared
import com.keyboardkit.settings.ui.SettingsRow
import com.keyboardkit.settings.ui.SettingsScreenSection
import com.keyboardkit.settings.ui.SettingsToggleRow

/**
 * A toggle that enables the bold font and the custom button height, which it sets to [ACCESSIBILITY_MODE_BUTTON_HEIGHT].
 *
 * This is shown at the top of the accessibility settings screen, as a quick way to try out the accessibility settings.
 */
@Composable
fun AccessibilityModeToggleRow() {
    val settings = KeyboardAccessibilitySettings.shared(LocalContext.current)
    val isBoldFontEnabled by settings.isBoldFontEnabled.collectAsStateWithLifecycle()
    val isButtonHeightEnabled by settings.isButtonHeightEnabled.collectAsStateWithLifecycle()
    val isEnabled = isBoldFontEnabled && isButtonHeightEnabled
    val setEnabled: (Boolean) -> Unit = { enabled ->
        settings.buttonHeightLandscape.value = ACCESSIBILITY_MODE_BUTTON_HEIGHT
        settings.buttonHeightPortrait.value = ACCESSIBILITY_MODE_BUTTON_HEIGHT
        settings.buttonHeightFloatingLandscape.value = ACCESSIBILITY_MODE_BUTTON_HEIGHT
        settings.buttonHeightFloatingPortrait.value = ACCESSIBILITY_MODE_BUTTON_HEIGHT
        settings.isBoldFontEnabled.value = enabled
        settings.isButtonHeightEnabled.value = enabled
    }
    SettingsScreenSection {
        SettingsToggleRow("Accessibility Mode", isEnabled, subtitle = "Bold text and ${ACCESSIBILITY_MODE_BUTTON_HEIGHT.toInt()} dp buttons", onChange = setEnabled)
    }
}

private const val ACCESSIBILITY_MODE_BUTTON_HEIGHT = 65.0

/** A row that shows whether the app can record audio for dictation, with a button to allow it if not. */
@Composable
fun DictationPermissionRow() {
    val context = LocalContext.current
    val isAuthorized: Boolean by rememberIsDictationAuthorized()
    SettingsScreenSection {
        SettingsRow("Microphone Access") {
            if (isAuthorized) {
                Text("Allowed", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                TextButton({ context.requestDictationAuthorization() }) { Text("Allow") }
            }
        }
    }
}
