plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "mx.edu.utng.arg.database"
    compileSdk = 36

    defaultConfig {
        applicationId = "mx.edu.utng.arg.database"
        minSdk = 24
        targetSdk = 36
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
    kotlin {
        jvmToolchain {
            languageVersion.set(JavaLanguageVersion.of(11))
        }
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
// Ajusta la versión del compiler de Compose según tu BOM
        kotlinCompilerExtensionVersion = "1.5.3";
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}";
        }
    }
}

dependencies {


    dependencies {
        // Core
        implementation("androidx.core:core-ktx:1.10.1")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
        implementation("androidx.activity:activity-compose:1.7.2")

        // Compose (usando BOM)
        implementation(platform("androidx.compose:compose-bom:2025.10.00"))
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-graphics")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.material3:material3")

        // Room
        implementation("androidx.room:room-runtime:2.8.2")
        implementation("androidx.room:room-ktx:2.8.2")
        ksp("androidx.room:room-compiler:2.8.2")

        // Testing / Debug
        testImplementation("junit:junit:4.13.2")
        debugImplementation("androidx.compose.ui:ui-tooling")
    }

}