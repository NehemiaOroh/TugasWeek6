plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // jika pakai kapt untuk Glide uncomment baris berikut:
    // id("org.jetbrains.kotlin.kapt")
}

android {
    namespace = "com.example.tugas_week_6"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.tugas_week_6"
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // core
    implementation("androidx.core:core-ktx:1.10.1")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.activity:activity-ktx:1.8.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // UI components for assignment
    implementation("androidx.recyclerview:recyclerview:1.3.1")
    implementation("androidx.cardview:cardview:1.0.0")

    // image loader
    implementation("com.github.bumptech.glide:glide:4.14.2")
    // jika menggunakan kapt untuk Glide (anotasi compiler), aktifkan baris ini:
    // kapt("com.github.bumptech.glide:compiler:4.14.2")

    // testing (tetap)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
