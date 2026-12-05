pluginManagement {
    val flutterSdkPath = run {
        val properties = java.util.Properties()

        file("local.properties").inputStream().use { stream ->
            properties.load(stream)
        }
        val flutterSdkPath = properties.getProperty("flutter.sdk")
        require(flutterSdkPath != null) {
            "flutter.sdk not set in local.properties"
        }
        flutterSdkPath
    }
    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")

    repositories{
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    }
plugins {
    id("dev.flutter.flutter-plugin-loader")
    id("com.android.application") version "9.4.1" apply false
    id("org.jetbrains.kotlin.android") version "2.4.21" apply false
}
include(":app")

