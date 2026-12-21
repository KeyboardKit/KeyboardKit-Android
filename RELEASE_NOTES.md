# Release notes

[KeyboardKit](https://github.com/KeyboardKit/KeyboardKit) honors semantic versioning, with the following strategy:

* Deprecations can happen at any time.
* Deprecations are removed in `major` updates.
* Breaking changes should only occur in `major` updates.
* Breaking changes can occur in `minor` updates, if the alternative is worse.
* Beta version release tags are removed after the next minor or major version.

This document covers the current major version. See older versions for older release notes.



## 11.4

### 💡 Autocomplete

* `keyboardkit-autocomplete-plugin`'s `Langlot` autocomplete engine now supports 20+ languages.
* `keyboardkit-autocomplete-plugin`'s `Langlot` autocomplete engine now uses the latest Langlot library.
* `keyboardkit-autocomplete-plugin`'s `Langlot` autocomplete engine now downloads its language files from a new location.

### 🌱 Essentials

* `KeyboardSettings` has a new `.spacebarLongPressDelay` setting that sets the delay for its long press action.
* `KeyboardSettingsScreen` has a new long press delay stepper in its spacebar section, after the action picker.
* `LongPressEffect` has a new `timeout` parameter that can be used to customize the long press delay.
* `timeoutLongPress` is now 500 milliseconds instead of 400, to match the iOS version.

### ♿️ Accessibility

* `KeyboardAccessibilitySettingsScreen` has a new "long press" section with action callout and spacebar delays.
* `KeyboardAccessibilitySettings` has a new `.isHighContrastEnabled` setting that increases the keyboard contrast.
* `KeyboardAccessibilitySettingsScreen` has a new "Increase Contrast" toggle for the new high contrast setting.
* `KeyboardView` now increases its contrast when the system contrast (Android 14+) or the new setting is enabled.
* `KeyboardPreview` now shows an increased contrast when the system contrast (Android 14+) or the new setting is enabled.

### 📱 App

* `KeyboardAppHomeScreen` now links to the new `KeyboardCalloutSettingsScreen`.
* `KeyboardAppHomeScreenVisibility` now has new, nested types for each section.
* `KeyboardAppHomeScreenVisibility` has replaced its `Boolean`-based section parameters with these types.

### 💬 Callouts

* `KeyboardCalloutSettings` has a new `.actionCalloutDelay` setting that sets the delay for the action callout.
* `KeyboardCalloutSettings` has a new `.isActionCalloutEnabled` setting that can be used to disable the callout.
* `KeyboardCalloutSettings` `.actionCalloutDelay` is used as the long press delay for all keys except space.
* `KeyboardCalloutSettingsScreen` is a new settings screen that can be used to manage input and action callout settings.

### 🎨 Themes

* `KeyboardTheme` has a new `.physical` theme collection that mimics classic hardware keyboards.
* `KeyboardTheme` has a new `.playful` theme collection with cotton candy, cuppy cake and neon nights styles.
* `KeyboardTheme` button styles now support borders and shadows, as well as a separate system key text color.
* `KeyboardTheme` button styles now have a `background` style that can define an image for each button type.
* `KeyboardBackgroundStyle` has a new `texture` that repeats a small image to fill the background.



## 0.1

This is the first beta release of KeyboardKit for Android.

### 💡 Autocomplete

* `AutocompleteService` has a new local `langlot`-based autocomplete engine.



## 0.0.1

This is the first alpha release of KeyboardKit for Android.

This version has full feature parity, except a local autocomplete engine.



[KeyboardKit]: https://github.com/KeyboardKit/KeyboardKit-Android
