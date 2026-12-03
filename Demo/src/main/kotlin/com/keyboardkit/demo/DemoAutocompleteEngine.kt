package com.keyboardkit.demo

import android.content.Context
import com.keyboardkit.autocomplete.AutocompleteEngine
import com.keyboardkit.plugins.autocomplete.PluginAutocompleteEngine
import com.keyboardkit.plugins.autocomplete.pluginAutocompleteEngine

/**
 * This object provides the demo's autocomplete engine, which uses the KeyboardKit autocomplete plugin's Langlot engine.
 *
 * The demo app and its keyboard share a single engine, since they run in the same process. The app uses it to download
 * languages in the language settings, and the keyboard uses it to autocomplete. A shared engine also means that the
 * keyboard sees a language as soon as the app downloads it.
 *
 * Langlot autocompletes the languages that you download in the language settings. KeyboardKit falls back to its local
 * engine for all other languages.
 */
object DemoAutocompleteEngine {

    /** The Langlot license key that the demo uses. Replace it with your own key to autocomplete with Langlot. */
    private const val LICENSE_KEY = "INSERT-KEY-HERE"

    @Volatile
    private var engine: PluginAutocompleteEngine? = null

    /** Get the shared demo engine, which is created the first time it's requested. */
    fun shared(context: Context): AutocompleteEngine =
        engine ?: synchronized(this) {
            engine ?: pluginAutocompleteEngine(
                PluginAutocompleteEngine.EngineType.langlot(LICENSE_KEY, context.applicationContext),
            ).also { engine = it }
        }
}
