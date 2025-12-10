plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

    // ✅ Tambahkan: PLUGIN COMPOSE COMPILER
    // Ini menyelesaikan pesan warning/error yang muncul sebelumnya.
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.newsfeedapp"
    compileSdk = 36 // Atau versi yang Anda gunakan

    defaultConfig {
        applicationId = "com.example.newsfeedapp"
        minSdk = 24 // Atau versi minimum Anda
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1" // Pastikan versi ini kompatibel
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

// =======================================================
// BLOK DEPENDENCIES UNTUK LIBRARY APLIKASI
// =======================================================

dependencies {

    // --- Dependensi Android Core & Compose (UI) ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // --- Dependensi Networking (Wajib untuk Tugas) ---
    // Retrofit dan GSON untuk HTTP dan Parsing JSON
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // --- Dependensi Testing ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}