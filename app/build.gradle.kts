plugins {
    id("com.android.application")
}

// Versione automatica: il numero cresce da solo a ogni compilazione su GitHub
val appVersion: Int = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()

android {
    namespace = "it.listaspesa.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "it.listaspesa.app"
        minSdk = 24
        targetSdk = 34
        versionCode = appVersion
        versionName = "1.0.$appVersion"
    }

    signingConfigs {
        create("release") {
            storeFile = file("listaspesa.keystore")
            storeType = "jks"
            storePassword = "listaspesa"
            keyAlias = "listaspesa"
            keyPassword = "listaspesa"
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
        }
    }

    lint {
        checkReleaseBuilds = false
        abortOnError = false
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
