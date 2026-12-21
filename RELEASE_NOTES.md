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

* `KeyboardSettings` has a new `spacebarLongPressDelay` setting that defines how long to press space to trigger a long press.
* `KeyboardSettingsScreen` has a new long press delay stepper in its spacebar section.

### 💬 Callouts

* `KeyboardCalloutSettings` has a new `actionCalloutDelay` setting that defines how long to press a key to show an action callout.
* `KeyboardCalloutSettings.actionCalloutDelay` is used as long press delay for all keys except space, and is by default 0.5 seconds.
* `KeyboardCalloutSettings` has a new `isActionCalloutEnabled` setting that can be used to disable action callouts.
* `KeyboardCalloutSettingsScreen` is a new screen that can be used to manage callout settings.
* `KeyboardAppHomeScreen` now links to the new `KeyboardCalloutSettingsScreen`.
* `KeyboardAppHomeScreenVisibility` has new, nested types for each section, e.g. `FeatureSettingsSection`.
* `KeyboardAppHomeScreenVisibility` section properties now use these types instead of `Boolean`.
* `KeyboardAccessibilitySettingsScreen` has a new long press section with the action callout and spacebar delays.
* `KeyboardAccessibilitySettingsScreen` now uses a "Buttons" title for its first section.
* `KeyboardLocalization` has a new `callouts` property with localized callout texts.
* `LongPressEffect` has a new `timeout` parameter.
* `timeoutLongPress` is now 500 milliseconds instead of 400, like on iOS.



## 0.1

This is the first beta release of KeyboardKit for Android.

### 💡 Autocomplete

* `AutocompleteService` has a new local `langlot`-based autocomplete engine.



## 0.0.1

This is the first alpha release of KeyboardKit for Android.

This version has full feature parity, except a local autocomplete engine.



[KeyboardKit]: https://github.com/KeyboardKit/KeyboardKit-Android
