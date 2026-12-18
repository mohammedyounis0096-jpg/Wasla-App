plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.rawasem.corehrmobile"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rawasem.corehrmobile"
        minSdk = 23
        targetSdk = 35
        versionCode = 4
        versionName = "1.3.0"
    }

    signingConfigs {
        create("release") {
            storeFile = file(requireNotNull(System.getenv("ANDROID_KEYSTORE_PATH")) {
                "ANDROID_KEYSTORE_PATH is not configured"
            })
            storePassword = requireNotNull(System.getenv("ANDROID_KEYSTORE_PASSWORD")) {
                "ANDROID_KEYSTORE_PASSWORD is not configured"
            }
            keyAlias = requireNotNull(System.getenv("ANDROID_KEY_ALIAS")) {
                "ANDROID_KEY_ALIAS is not configured"
            }
            keyPassword = requireNotNull(System.getenv("ANDROID_KEY_PASSWORD")) {
                "ANDROID_KEY_PASSWORD is not configured"
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.webkit:webkit:1.12.1")
}
