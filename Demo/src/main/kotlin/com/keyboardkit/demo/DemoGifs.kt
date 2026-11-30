package com.keyboardkit.demo

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.keyboardkit.gifs.GifProvider
import com.keyboardkit.gifs.giphy
import com.keyboardkit.gifs.klipy
import com.keyboardkit.settings.ui.KeyboardSettingsPicker
import com.keyboardkit.settings.ui.SettingsScreenSection

/**
 * The GIF providers that the demo can use. The demo has no API keys, so you must paste a key for the provider in the
 * GIF settings screen, which stores it on the device.
 */
enum class DemoGifProviderType(val id: String, val title: String) {
    None("none", "None"),
    Giphy("giphy", "GIPHY"),
    Klipy("klipy", "KLIPY");

    /** Create a provider with a certain [apiKey], if the type has a provider and the key isn't blank. */
    fun provider(apiKey: String): GifProvider? {
        if (apiKey.isBlank()) return null
        return when (this) {
            None -> null
            Giphy -> GifProvider.giphy(apiKey.trim())
            Klipy -> GifProvider.klipy(apiKey.trim())
        }
    }

    companion object {
        fun fromId(id: String?): DemoGifProviderType = entries.firstOrNull { it.id == id } ?: None
    }
}

/** The demo's GIF provider configuration, which is stored on the device and shared by the app and the keyboard. */
object DemoGifConfig {
    private const val PREFERENCES_NAME = "com.keyboardkit.demo.gifs"
    private const val PROVIDER_KEY = "provider"
    private const val API_KEY_PREFIX = "apiKey."

    fun preferences(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun providerType(preferences: SharedPreferences): DemoGifProviderType =
        DemoGifProviderType.fromId(preferences.getString(PROVIDER_KEY, null))

    fun setProviderType(preferences: SharedPreferences, type: DemoGifProviderType) {
        preferences.edit().putString(PROVIDER_KEY, type.id).apply()
    }

    /** The API key for a certain provider type, which is stored per provider so switching keeps both keys. */
    fun apiKey(preferences: SharedPreferences, type: DemoGifProviderType): String =
        preferences.getString(API_KEY_PREFIX + type.id, null).orEmpty()

    fun setApiKey(preferences: SharedPreferences, type: DemoGifProviderType, apiKey: String) {
        preferences.edit().putString(API_KEY_PREFIX + type.id, apiKey).apply()
    }

    /** The provider to use, if a provider is picked and has an API key. */
    fun provider(preferences: SharedPreferences): GifProvider? {
        val type: DemoGifProviderType = providerType(preferences)
        return type.provider(apiKey(preferences, type))
    }
}

/**
 * A GIF provider section, where you can pick a GIF provider and paste its API key.
 *
 * The demo shows this on its home screen, since the home screen only links to the GIF settings if the app has a GIF
 * provider, like on iOS. [onProviderChange] is called with the new provider, if any, when the provider or key changes.
 */
@Composable
fun DemoGifProviderSection(onProviderChange: (GifProvider?) -> Unit = {}) {
    val context = LocalContext.current
    val preferences: SharedPreferences = remember { DemoGifConfig.preferences(context) }
    var type: DemoGifProviderType by remember { mutableStateOf(DemoGifConfig.providerType(preferences)) }
    var apiKey: String by remember(type) { mutableStateOf(DemoGifConfig.apiKey(preferences, type)) }
    SettingsScreenSection(footer = if (type == DemoGifProviderType.None) null else "The key is only stored on this device.") {
        KeyboardSettingsPicker("GIF Provider", type, DemoGifProviderType.entries, { it.title }) { value ->
            type = value
            DemoGifConfig.setProviderType(preferences, value)
            onProviderChange(DemoGifConfig.provider(preferences))
        }
        if (type != DemoGifProviderType.None) {
            OutlinedTextField(
                value = apiKey,
                onValueChange = {
                    apiKey = it
                    DemoGifConfig.setApiKey(preferences, type, it)
                    onProviderChange(type.provider(it))
                },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                label = { Text("${type.title} API Key") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(autoCorrectEnabled = false, keyboardType = KeyboardType.Ascii),
            )
        }
    }
}
