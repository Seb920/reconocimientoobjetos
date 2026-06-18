plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.reconocimientoobjetos"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.reconocimientoobjetos"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.19.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.14.0")
    implementation("androidx.activity:activity-ktx:1.13.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")

    implementation("com.google.mlkit:image-labeling:17.0.9")
}