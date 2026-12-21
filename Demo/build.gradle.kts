plugins {
    id("com.android.application")
    kotlin("plugin.compose")
}

kotlin { jvmToolchain(17) }

android {
    namespace = "com.keyboardkit.demo"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.keyboardkit.demo"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    androidResources {
        generateLocaleConfig = true
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            // Signs the release build with the debug key, so that it can be installed for testing.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

dependencies {
    implementation("com.keyboardkit:keyboardkit:11.4.0")
    implementation("com.keyboardkit:keyboardkit-autocomplete-plugin:11.4.0")

    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.core:core-splashscreen:1.2.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.10.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.11.2")
    debugImplementation("androidx.compose.ui:ui-tooling:1.11.2")
}
