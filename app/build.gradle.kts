plugins {
    id("com.android.application")
}

android {
    namespace = "com.firmament.helper"
    compileSdk {
        version = release(36)
    }
    defaultConfig {
        applicationId = "com.firmament.helper"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
        ndk { abiFilters += listOf("arm64-v8a") }
    }
    // A fixed public test key (see signing/README.md); replace it with your own release key before publishing widely.
    signingConfigs {
        create("helper") {
            storeFile = System.getenv("HELPER_KEYSTORE")?.let { file(it) } ?: rootProject.file("signing/helper-test.jks")
            storePassword = System.getenv("HELPER_KEYSTORE_PASSWORD") ?: "helper-test"
            keyAlias = System.getenv("HELPER_KEY_ALIAS") ?: "helper"
            keyPassword = System.getenv("HELPER_KEY_PASSWORD") ?: "helper-test"
        }
    }
    buildTypes {
        debug { signingConfig = signingConfigs.getByName("helper") }
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("helper")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // GPL-3.0 Android yt-dlp wrapper. This is why Firmament Helper is open source (GPL-3.0).
    implementation("io.github.junkfood02.youtubedl-android:library:0.18.1")
    implementation("androidx.core:core-ktx:1.13.1")
}
