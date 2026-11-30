<p align="center">
    <img src="Resources/Icon-2026.png" alt="KeyboardKit Icon" width="250" />
</p>


# KeyboardKit for Android

KeyboardKit lets you create amazing [custom keyboards][About] with a few lines of code, using Kotlin & Jetpack Compose.

This is the Android version of [KeyboardKit][KeyboardKit-iOS]. It can be extended with [KeyboardKit Pro][Pro], which unlocks Pro features, like 110+ locales, autocomplete, an emoji keyboard, themes, and much more.

> [!IMPORTANT]
> KeyboardKit for Android is in alpha. Its versions follow KeyboardKit for iOS, but APIs may change while in alpha.



## Installation

KeyboardKit's release binaries are attached to [KeyboardKit-Binaries][Binaries] releases, together with the iOS binaries of the same version. An Ivy repository points to the release downloads to your `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        exclusiveContent {
            forRepository {
                ivy("https://github.com/KeyboardKit/KeyboardKit-Binaries/releases/download") {
                    patternLayout { artifact("[revision]/[artifact].[ext]") }
                    metadataSources { gradleMetadata() }
                }
            }
            filter { includeGroup("com.keyboardkit") }
        }
    }
}
```

Then add KeyboardKit to your app's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.keyboardkit:keyboardkit:11.3.2")
}
```

`com.keyboardkit:keyboardkit` depends on `com.keyboardkit:keyboardkit-core`, which Gradle auto-resolves.

KeyboardKit requires Android 7.0 (API 24) or later, Java 17, and Kotlin 2.3 or later.



## iOS

KeyboardKit is also available for [iOS][iOS].



## Getting Started

The easiest way to set up KeyboardKit is to first create a `KeyboardApp` value for your app:

```kotlin
import com.keyboardkit.app.KeyboardApp
import com.keyboardkit.licensing.LicenseType

val KeyboardApp.Companion.myApp: KeyboardApp
    get() = KeyboardApp(
        name = "My Keyboard",
        licenseType = LicenseType.Gumroad("your-key-here"),  // Needed for KeyboardKit Pro!
    )
```

Next, create a keyboard service that inherits `KeyboardService`, and call `setupKeyboardKit` when it's created:

```kotlin
import com.keyboardkit.app.KeyboardApp
import com.keyboardkit.service.KeyboardService

class MyKeyboardService : KeyboardService() {

    override fun onCreate() {
        super.onCreate()
        setupKeyboardKit(KeyboardApp.myApp) { result ->
            // If `result` is a success, the setup did succeed.
        }
    }
}
```

This will register your license, if the app defines a license key, and sets up the locales and features that it unlocks.

KeyboardKit registers its own `KeyboardService` as a custom keyboard. Replace it with your service in your app's `AndroidManifest.xml`:

```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application>
        <!-- Removes the standard KeyboardKit keyboard. -->
        <service
            android:name="com.keyboardkit.service.KeyboardService"
            tools:node="remove" />

        <!-- Registers your keyboard. -->
        <service
            android:name=".MyKeyboardService"
            android:exported="true"
            android:permission="android.permission.BIND_INPUT_METHOD"
            android:directBootAware="true"
            android:label="My Keyboard">
            <intent-filter>
                <action android:name="android.view.InputMethod" />
            </intent-filter>
            <meta-data
                android:name="android.view.im"
                android:resource="@xml/method" />
        </service>
    </application>
</manifest>
```

The `@xml/method` resource describes the keyboard to the system, and comes with KeyboardKit. You can add your own `res/xml` file to define subtypes and a settings activity.

To use the keyboard, enable it in the system's keyboard settings, which most have under **Settings > System > Languages & input**. Then switch to it with the keyboard switcher.







## Features

KeyboardKit has a free keyboard engine, while [KeyboardKit Pro][Pro] unlocks [110+ locales][Localization] and more powerful features:

* 🌱 [Essentials][Essentials] - Essential utilities, models, services & views.
* ⌨️ [Essentials - KeyboardView][Essentials-KeyboardView] - Render a native-looking, fully customizable keyboard.
* 💥 [Actions][Actions] - Trigger & handle keyboard-related actions.
* 🤖 [AI][AI] - Features that are needed by AI-based keyboards.
* 📱 [App][App] - App-specific utilities, settings, screens, etc.
* 💡 [Autocomplete][Autocomplete] - Autocomplete and autocorrect as the user types.
* 🗯 [Callouts][Callouts] - Show input & secondary action callouts.
* 📋 [Clipboard][Clipboard] - Create custom clips and integrate with the system clipboard.
* 🎤 [Dictation][Dictation] - Trigger dictation from the keyboard.
* 😀 [Emojis][Emojis] - Emoji models, an emoji keyboard, etc.
* 🔉 [Feedback][Feedback] - Trigger audio & haptic feedback with ease.
* 𝒜 [Fonts][Fonts] - Type with other fonts than the standard system font.
* 🏠 [Host][Host] - Identify and open the host application.
* 🔣 [Layout][Layout] - A dynamic, customizable keyboard layout engine.
* 🌐 [Localization][Localization] - Locale-specific utilities for all supported locales.
* 🗺️ [Navigation][Navigation] - Open urls and other apps from the keyboard.
* 👁 [Previews][Previews] - Keyboard & theme previews for in-app use.
* 📄 [Proxy][Proxy] - Extend the text document proxy with more capabilities.
* ⚙️ [Settings][Settings] - Sync keyboard settings across targets, and link to System Settings.
* 🩺 [Status][Status] - Detect if a keyboard is enabled, has full access, etc.
* 🎨 [Styling][Styling] - Style your keyboard to great extent.
* 📝 [Text Input][Text-Input] - Keyboard text input fields, Vietnamese & Korean support, etc.
* 🍭 [Themes][Themes] - A theme engine with many pre-defined themes.



## Documentation

The [online documentation][Documentation] has a [getting started guide][Getting-Started], [feature articles][Feature-Articles], code samples, [developer guides][Developer-Guides], etc.

> [!NOTE]
> We are still working on the Android documentation. Until it's done, please see the iOS documentation, which refers to the very similar iOS APIs.



## Demo App

The `Demo` folder has a demo app that shows how to set up a main app and its keyboard extension, show keyboard status, provide in-app settings, link to system settings, apply custom styles, etc.


## KeyboardKit App

The [KeyboardKit app][KeyboardKit-App] on the App Store lets you download and try KeyboardKit without having to write any code. We are looking into creating an Android version for the Play Store.



## Contact

Feel free to reach out if you have questions, and follow our blog and social media accounts for the latest news:

* Website: [keyboardkit.com][Website]
* E-mail: [info@keyboardkit.com][Email]
* Bluesky: [@keyboardkit.bsky.social][Bluesky]
* Mastodon: [@keyboardkit@techhub.social][Mastodon]



## License

KeyboardKit is closed-source. See the [LICENSE][License] file for more info.



[Email]: mailto:info@keyboardkit.com
[Website]: https://keyboardkit.com
[Bluesky]: https://bsky.app/profile/keyboardkit.bsky.social
[Mastodon]: https://techhub.social/@keyboardkit

[About]: https://keyboardkit.com/about
[iOS]: https://github.com/keyboardkit/keyboardkit
[KeyboardKit-App]: https://keyboardkit.com/app

[Pro]: https://keyboardkit.com/pro
[Documentation]: https://docs.keyboardkit.com
[License]: https://github.com/KeyboardKit/KeyboardKit/blob/master/LICENSE

[Getting-Started]: https://docs.keyboardkit.com/documentation/keyboardkit/getting-started-article
[Essentials]: https://docs.keyboardkit.com/documentation/keyboardkit/essentials-article
[Essentials-KeyboardView]: https://docs.keyboardkit.com/documentation/keyboardkit/essentials-keyboardview
[Developer-Guides]: https://docs.keyboardkit.com/documentation/keyboardkit/developer-articles
[Feature-Articles]: https://docs.keyboardkit.com/documentation/keyboardkit/features-articles

[Actions]: https://docs.keyboardkit.com/documentation/keyboardkit/actions-article
[AI]: https://docs.keyboardkit.com/documentation/keyboardkit/ai-article
[App]: https://docs.keyboardkit.com/documentation/keyboardkit/app-article
[Autocomplete]: https://docs.keyboardkit.com/documentation/keyboardkit/autocomplete-article
[Buttons]: https://docs.keyboardkit.com/documentation/keyboardkit/buttons-article
[Callouts]: https://docs.keyboardkit.com/documentation/keyboardkit/callouts-article
[Clipboard]: https://docs.keyboardkit.com/documentation/keyboardkit/clipboard-article
[Dictation]: https://docs.keyboardkit.com/documentation/keyboardkit/dictation-article
[Emojis]: https://docs.keyboardkit.com/documentation/keyboardkit/emojis-article
[External]: https://docs.keyboardkit.com/documentation/keyboardkit/external-keyboards-article
[Feedback]: https://docs.keyboardkit.com/documentation/keyboardkit/feedback-article
[Fonts]: https://docs.keyboardkit.com/documentation/keyboardkit/fonts-article
[Host]: https://docs.keyboardkit.com/documentation/keyboardkit/host-article
[Layout]: https://docs.keyboardkit.com/documentation/keyboardkit/layout-article
[Localization]: https://docs.keyboardkit.com/documentation/keyboardkit/localization-article
[Navigation]: https://docs.keyboardkit.com/documentation/keyboardkit/navigation-article
[Previews]: https://docs.keyboardkit.com/documentation/keyboardkit/previews-article
[Proxy]: https://docs.keyboardkit.com/documentation/keyboardkit/proxy-article
[Settings]: https://docs.keyboardkit.com/documentation/keyboardkit/settings-article
[Status]: https://docs.keyboardkit.com/documentation/keyboardkit/status-article
[Styling]: https://docs.keyboardkit.com/documentation/keyboardkit/styling-article
[Text-Input]: https://docs.keyboardkit.com/documentation/keyboardkit/textinput-article
[Themes]: https://docs.keyboardkit.com/documentation/keyboardkit/themes-article
