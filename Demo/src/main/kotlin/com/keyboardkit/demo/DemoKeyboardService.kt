package com.keyboardkit.demo

import android.content.SharedPreferences
import com.keyboardkit.app.KeyboardApp
import com.keyboardkit.service.KeyboardService

/**
 * This keyboard service is used by the demo app, and shows how to set up KeyboardKit for an app.
 *
 * The service sets up KeyboardKit for the demo app, which registers the demo license, which unlocks the Pro features
 * that the keyboard uses. It dictates with the system speech recognizer, which needs the app to be allowed to record
 * audio. It also sets a GIF provider from the [DemoGifConfig], which you set up in the demo app's GIF settings screen,
 * and updates it when the configuration changes.
 *
 * The demo autocompletes with the [DemoAutocompleteEngine], which uses the KeyboardKit autocomplete plugin for the languages
 * that you download in the demo app's language settings.
 */
class DemoKeyboardService : KeyboardService() {
    private lateinit var gifPreferences: SharedPreferences

    // Shared preferences only keep weak references to listeners, so the service must keep a strong reference.
    private val gifPreferencesListener = SharedPreferences.OnSharedPreferenceChangeListener { preferences, _ ->
        services.gifProvider = DemoGifConfig.provider(preferences)
    }

    override fun onCreate() {
        super.onCreate()
        setupKeyboardKit(KeyboardApp.keyboardKitDemo, autocompleteEngine = DemoAutocompleteEngine.shared(this))
        gifPreferences = DemoGifConfig.preferences(this)
        services.gifProvider = DemoGifConfig.provider(gifPreferences)
        gifPreferences.registerOnSharedPreferenceChangeListener(gifPreferencesListener)
    }

    override fun onDestroy() {
        gifPreferences.unregisterOnSharedPreferenceChangeListener(gifPreferencesListener)
        super.onDestroy()
    }
}
