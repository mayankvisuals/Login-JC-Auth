

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.gms.google-services")

}

android {
    namespace = "com.devmayank.loginjcauth"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.devmayank.loginjcauth"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // AndroidX Core & Lifecycle
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx) // For lifecycle-aware components
    implementation(libs.androidx.activity.compose)     // For integrating Compose with Activities

    // Jetpack Compose
    implementation(platform(libs.androidx.compose.bom)) // Compose Bill of Materials (BoM) - manages versions for Compose libraries
    implementation(libs.androidx.ui)                    // Core Compose UI
    implementation(libs.androidx.ui.graphics)           // Compose Graphics
    implementation(libs.androidx.material3)             // Material Design 3 Components for Compose
    implementation(libs.androidx.ui.tooling.preview)    // For Composable previews in Android Studio
    debugImplementation(libs.androidx.ui.tooling)       // For UI tooling like Layout Inspector (debug builds only)

    // Navigation
    implementation(libs.androidx.navigation.compose.android) // Jetpack Navigation for Compose

    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:34.2.0")) // Firebase BoM - manages versions for Firebase libraries
    // Make sure "34.2.0" is the latest or desired version
    implementation("com.google.firebase:firebase-analytics")          // Firebase Analytics
    implementation("com.google.firebase:firebase-auth")               // Firebase Authentication (ktx version is included by default with BoM)

    // Testing
    testImplementation(libs.junit) // JUnit 4 for unit tests
    androidTestImplementation(libs.androidx.junit) // AndroidX Test Library for JUnit
    androidTestImplementation(libs.androidx.espresso.core) // Espresso for UI tests
    androidTestImplementation(platform(libs.androidx.compose.bom)) // Compose BoM for testing libraries
    androidTestImplementation(libs.androidx.ui.test.junit4)      // Compose UI testing with JUnit4
    debugImplementation(libs.androidx.ui.test.manifest)        // For UI test manifest (debug builds only)

    // --- POTENTIALLY REMOVE/REVIEW THE FOLLOWING ---
    // implementation(libs.androidx.navigation.compose.jvmstubs)
    // This 'jvmstubs' dependency is often for specific preview or testing scenarios outside a full Android environment.
    // If your app is a standard Android app and you don't have a specific need for it,
    // you might not need this. If removing it causes issues with your previews or specific tests, then re-add it.
    // For general Compose Navigation in an Android app, libs.androidx.navigation.compose.android is the primary one.
}
