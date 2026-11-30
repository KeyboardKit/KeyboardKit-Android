pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
    }
    plugins {
        id("com.android.application") version "9.2.1"
        kotlin("plugin.compose") version "2.3.21"
    }
}

rootProject.name = "KeyboardKitDemo"

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // KeyboardKit is attached to the KeyboardKit-Binaries releases. See the README for more info.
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
