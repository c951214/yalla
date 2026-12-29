plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.c9voiceparty.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.c9voiceparty.app"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
