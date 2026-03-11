plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.petkommobilapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.petkommobilapp"
        minSdk = 24
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.core)
    //implementation(libs.zxing.android.embedded)
    //implementation(libs.zxing)
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.logging.interceptor)
    implementation(libs.zxing.android.embedded)
    implementation(libs.library)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation(libs.swiperefreshlayout)
    implementation(files("D:\\omercubukluoz\\PetkomMobilAPP\\app\\libs\\Newland-NSDK-2.4.1.aar"))
    //implementation(libs.maskededittext)
    //implementation(libs.escpos.android)
    //implementation(libs.escpos.thermalprinter.android)
    //implementation(libs.colorpicker)
    //implementation(libs.appcompat.v7)
    //implementation project(path: ':thermalPrinter')
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}