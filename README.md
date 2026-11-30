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



## Contact

Feel free to reach out if you have questions or feedback:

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
[Pro]: https://keyboardkit.com/pro
[KeyboardKit-iOS]: https://github.com/KeyboardKit/KeyboardKit
[Binaries]: https://github.com/KeyboardKit/KeyboardKit-Binaries/releases
[License]: LICENSE
