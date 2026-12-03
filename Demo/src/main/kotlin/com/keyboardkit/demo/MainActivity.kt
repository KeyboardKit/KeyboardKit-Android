package com.keyboardkit.demo

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.keyboardkit.app.KeyboardApp
import com.keyboardkit.app.KeyboardAppHomeScreenItem
import com.keyboardkit.app.KeyboardAppOpenReason
import com.keyboardkit.app.LocalKeyboardAppContext
import com.keyboardkit.app.ui.KeyboardAppHomeScreen
import com.keyboardkit.app.ui.KeyboardAppHomeScreenDetail
import com.keyboardkit.app.ui.KeyboardAppOpenReasonMessageView
import com.keyboardkit.app.ui.KeyboardAppView
import com.keyboardkit.app.ui.collectOpenReasonCaseAsState
import com.keyboardkit.gifs.GifProvider
import com.keyboardkit.keyboard.DisplayMode
import com.keyboardkit.licensing.License
import com.keyboardkit.settings.ui.DictationSettingsScreen
import com.keyboardkit.settings.ui.KeyboardAccessibilitySettingsScreen
import com.keyboardkit.settings.ui.SettingsLinkRow
import com.keyboardkit.settings.ui.SettingsRow
import com.keyboardkit.settings.ui.SettingsScreenLayout
import com.keyboardkit.settings.ui.SettingsScreenSection
import com.keyboardkit.status.ui.KeyboardStatusSectionVisibility
import com.keyboardkit.status.ui.LocalKeyboardStatusSectionVisibility
import com.keyboardkit.util.KkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT), navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT))
        super.onCreate(savedInstanceState)
        setContent {
            KkTheme { KeyboardAppView(KeyboardApp.keyboardKitDemo, autocompleteEngine = DemoAutocompleteEngine.shared(this)) { DemoHomeScreen() } }
        }
    }
}

fun Context.toast(txt: CharSequence, duration: Int = Toast.LENGTH_LONG) {
    Toast.makeText(this, txt, duration).show()
}

fun Context.toast(txt: Int, duration: Int = Toast.LENGTH_LONG) {
    Toast.makeText(this, txt, duration).show()
}

fun Context.toasty(txt: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, txt, duration).show()
}

fun Context.toasty(txt: Int, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, txt, duration).show()
}

fun invokeMainActivity(ctx: Context) {
    ctx.startActivity(Intent().apply {
        setClass(ctx, MainActivity::class.java)
        setFlags(Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED or Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP)
    })
}
/**
 * The demo home screen, which is a KeyboardKit home screen with some demo content.
 *
 * The header shows a message when the keyboard opens the app. The footer lets you pick a GIF provider and has text
 * fields to try out the keyboard. The screens with demo specific headers are shown by the demo.
 */
@Composable
fun DemoHomeScreen() {
    val context = LocalContext.current
    var gifProvider: GifProvider? by remember { mutableStateOf(DemoGifConfig.provider(DemoGifConfig.preferences(context))) }
    val app: KeyboardApp = remember(gifProvider) { KeyboardApp.keyboardKitDemo.copy(gifProvider = gifProvider) }
    val capitalizationMode: MutableState<KeyboardCapitalization> = remember { mutableStateOf(KeyboardCapitalization.Words) }
    // The demo always shows the status, while the section by default only shows up when the keyboard needs attention.
    CompositionLocalProvider(LocalKeyboardStatusSectionVisibility provides KeyboardStatusSectionVisibility(section = DisplayMode.Always, active = DisplayMode.Always)) {
        // The list pads the navigation bar itself, which the IME padding includes when the keyboard is shown.
        KeyboardAppHomeScreen(
            app = app,
            modifier = Modifier.fillMaxSize().imePadding(),
            header = {
                // The demo shows a message when the keyboard opens the app, for instance with the keyboard's settings key.
                val openReason: KeyboardAppOpenReason? by LocalKeyboardAppContext.current.collectOpenReasonCaseAsState()
                KeyboardAppOpenReasonMessageView(openReason, Modifier.padding(horizontal = 16.dp, vertical = 8.dp).clip(RoundedCornerShape(16.dp)))
            },
            footer = { open ->
                Column(Modifier.padding(bottom = 8.dp)) {
                    SettingsScreenSection {
                        SettingsLinkRow("About", Icons.Outlined.Info) { open(DemoHomeScreenItems.about) }
                    }
                    DemoGifProviderSection { gifProvider = it }
                    Column(Modifier.padding(16.dp), spacedBy(8.dp)) {
                        Text("Text Fields", style = MaterialTheme.typography.headlineSmall)
                        DemoCapitalizationPicker(capitalizationMode)
                        DemoTextFields(capitalizationMode)
                    }
                }
            },
        ) { item, onBack -> DemoHomeScreenDetail(item, onBack) }
    }
}

/** The demo's custom home screen items. */
object DemoHomeScreenItems {
    val about: KeyboardAppHomeScreenItem = KeyboardAppHomeScreenItem.Custom("about")
}

/** A custom screen, which the home screen opens with a custom item, that shows information about the demo. */
@Composable
fun DemoAboutScreen(modifier: Modifier, onBack: () -> Unit) {
    val license: License? by License.currentUpdates.collectAsStateWithLifecycle()
    SettingsScreenLayout("About", modifier, onBack) {
        item {
            SettingsScreenSection {
                SettingsRow("App", subtitle = KeyboardApp.keyboardKitDemo.name)
                SettingsRow("Package", subtitle = LocalContext.current.packageName)
                SettingsRow("License", subtitle = license?.tier?.name ?: "None")
            }
        }
    }
}

/**
 * The screen for a home screen item, where the accessibility and dictation screens have demo specific headers, and the
 * custom items open demo screens.
 */
@Composable
fun DemoHomeScreenDetail(item: KeyboardAppHomeScreenItem, onBack: () -> Unit) {
    val modifier = Modifier.fillMaxSize()
    when (item) {
        KeyboardAppHomeScreenItem.AccessibilitySettings -> KeyboardAccessibilitySettingsScreen(modifier, onBack = onBack, header = { AccessibilityModeToggleRow() })
        DemoHomeScreenItems.about -> DemoAboutScreen(modifier, onBack)
        KeyboardAppHomeScreenItem.DictationSettings -> DictationSettingsScreen(modifier, onBack = onBack, header = { DictationPermissionRow() })
        else -> KeyboardAppHomeScreenDetail(item, modifier, onBack)
    }
}

@Preview(showBackground = true)
@Composable
fun DemoHomeScreenPreview() {
    MaterialTheme {
        DemoHomeScreen()
    }
}
