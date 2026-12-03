package com.keyboardkit.demo

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.keyboardkit.app.KeyboardApp
import com.keyboardkit.app.ui.KeyboardAppHomeScreen
import com.keyboardkit.app.ui.KeyboardAppHomeScreenVisibility
import com.keyboardkit.app.ui.KeyboardAppView
import com.keyboardkit.app.ui.LocalKeyboardAppHomeScreenVisibility
import com.keyboardkit.util.KkTheme

/** The activity that the system opens when the keyboard is tapped in the system's keyboard settings. */
class DemoSettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT), navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT))
        super.onCreate(savedInstanceState)
        setContent {
            KkTheme { KeyboardAppView(KeyboardApp.keyboardKitDemo, autocompleteEngine = DemoAutocompleteEngine.shared(this)) { DemoSettingsScreen(onBack = ::finish) } }
        }
    }
}

/** The demo's system settings screen, which is a KeyboardKit home screen with a title instead of an app icon. */
@Composable
fun DemoSettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val app: KeyboardApp = remember { KeyboardApp.keyboardKitDemo.copy(gifProvider = DemoGifConfig.provider(DemoGifConfig.preferences(context))) }
    CompositionLocalProvider(LocalKeyboardAppHomeScreenVisibility provides KeyboardAppHomeScreenVisibility(appIcon = false)) {
        KeyboardAppHomeScreen(
            app = app,
            modifier = Modifier.fillMaxSize().imePadding(),
            title = stringResource(R.string.settings_title),
            onBack = onBack,
        ) { item, goBack -> DemoHomeScreenDetail(item, goBack) }
    }
}

@Preview(showBackground = true)
@Composable
fun DemoSettingsScreenPreview() {
    MaterialTheme {
        DemoSettingsScreen(onBack = {})
    }
}
