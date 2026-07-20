plugins {
    id("com.android.application")
    id("kotlin-android")

    // Flutter plugin (must stay after Android + Kotlin)
    id("dev.flutter.flutter-gradle-plugin")

    // ✅ Google services plugin (Firebase)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.poulvet"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.example.poulvet"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:1.2.3")
    // ✅ Firebase BoM (manages versions automatically)
    implementation(platform("com.google.firebase:firebase-bom:34.12.0"))

    // 👉 Add Firebase products you need (examples below)

    // Analytics
    implementation("com.google.firebase:firebase-analytics")

    // Authentication (optional)
    // implementation("com.google.firebase:firebase-auth")

    // Firestore (optional)
    // implementation("com.google.firebase:firebase-firestore")

    // Messaging (optional)
    // implementation("com.google.firebase:firebase-messaging")
}