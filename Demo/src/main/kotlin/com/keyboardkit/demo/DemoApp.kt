package com.keyboardkit.demo

import com.keyboardkit.app.KeyboardApp
import com.keyboardkit.licensing.LicenseType

/** The app definition of the demo app, which the demo app and its keyboard use to register a KeyboardKit license. */
val KeyboardApp.Companion.keyboardKitDemo: KeyboardApp
    get() = KeyboardApp(
        name = "KeyboardKit Demo",
        licenseType = LicenseType.Gumroad("299B33C6-061C-4285-8189-90525BCAF098"),
    )
