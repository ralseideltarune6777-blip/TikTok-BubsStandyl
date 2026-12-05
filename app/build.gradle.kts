plugins {
    id("com.android.application")
}

android {
    namespace = "com.tiktokbubs"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.tiktokbubs"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

 dependencies {
    // Intentionally dependency-light: the first build is a native Android panel.
}
