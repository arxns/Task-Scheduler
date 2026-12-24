plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.tasksheulder"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.tasksheulder"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    val room_version = "3.0.3"

    implementation("androidx.room3:room3-runtime:$room_version")
    ksp("androidx.room3:room3-compiler:$room_version")
    implementation("androidx.room3:room3-common-iosarm64:3.0.3")
    implementation("androidx.room3:room3-common-iossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-common-js:3.0.3")
    implementation("androidx.room3:room3-common-jvm:3.0.3")
    implementation("androidx.room3:room3-common-linuxarm64:3.0.3")
    implementation("androidx.room3:room3-common-linuxx64:3.0.3")
    implementation("androidx.room3:room3-common-macosarm64:3.0.3")
    implementation("androidx.room3:room3-common-tvosarm64:3.0.3")
    implementation("androidx.room3:room3-common-tvossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-common-wasm-js:3.0.3")
    implementation("androidx.room3:room3-common-watchosarm64:3.0.3")
    implementation("androidx.room3:room3-common-watchosdevicearm64:3.0.3")
    implementation("androidx.room3:room3-common-watchossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-migration-iosarm64:3.0.3")
    implementation("androidx.room3:room3-migration-iossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-migration-js:3.0.3")
    implementation("androidx.room3:room3-migration-jvm:3.0.3")
    implementation("androidx.room3:room3-migration-linuxarm64:3.0.3")
    implementation("androidx.room3:room3-migration-linuxx64:3.0.3")
    implementation("androidx.room3:room3-migration-macosarm64:3.0.3")
    implementation("androidx.room3:room3-migration-tvosarm64:3.0.3")
    implementation("androidx.room3:room3-migration-tvossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-migration-wasm-js:3.0.3")
    implementation("androidx.room3:room3-migration-watchosarm64:3.0.3")
    implementation("androidx.room3:room3-migration-watchosdevicearm64:3.0.3")
    implementation("androidx.room3:room3-migration-watchossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-paging-android:3.0.3")
    implementation("androidx.room3:room3-paging-iosarm64:3.0.3")
    implementation("androidx.room3:room3-paging-iossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-paging-js:3.0.3")
    implementation("androidx.room3:room3-paging-jvm:3.0.3")
    implementation("androidx.room3:room3-paging-linuxarm64:3.0.3")
    implementation("androidx.room3:room3-paging-linuxx64:3.0.3")
    implementation("androidx.room3:room3-paging-macosarm64:3.0.3")
    implementation("androidx.room3:room3-paging-tvosarm64:3.0.3")
    implementation("androidx.room3:room3-paging-tvossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-paging-wasm-js:3.0.3")
    implementation("androidx.room3:room3-paging-watchosarm64:3.0.3")
    implementation("androidx.room3:room3-paging-watchosdevicearm64:3.0.3")
    implementation("androidx.room3:room3-paging-watchossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-android:3.0.3")
    implementation("androidx.room3:room3-runtime-iosarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-iossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-js:3.0.3")
    implementation("androidx.room3:room3-runtime-jvm:3.0.3")
    implementation("androidx.room3:room3-runtime-linuxarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-linuxx64:3.0.3")
    implementation("androidx.room3:room3-runtime-macosarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-tvosarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-tvossimulatorarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-wasm-js:3.0.3")
    implementation("androidx.room3:room3-runtime-watchosarm64:3.0.3")
    implementation("androidx.room3:room3-runtime-watchosdevicearm64:3.0.3")
    implementation("androidx.room3:room3-runtime-watchossimulatorarm64:3.0.3")

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.navigation.compose)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}