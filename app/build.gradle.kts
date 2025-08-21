plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "de.hsos.eventmate"
    compileSdk = 36

    defaultConfig {
        applicationId = "de.hsos.eventmate"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    viewBinding{
        enable = true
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
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.room.common.jvm)
    implementation(libs.room.runtime)
    implementation(libs.adapters)

    implementation("com.google.code.gson:gson:2.10.1")
    //implementation(libs.fragment)
    //implementation(libs.recyclerview)
    implementation(libs.firebase.crashlytics.buildtools)

    //implementation(libs.junit.junit)

    //implementation(libs.recyclerview)
    //implementation(libs.core)
    implementation(libs.ext.junit)
    testImplementation(libs.junit)
    implementation("androidx.recyclerview:recyclerview:1.3.0")
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    annotationProcessor(libs.room.compiler)



    //externe Biblothek für circle images
    implementation("de.hdodenhof:circleimageview:3.1.0")
    implementation("androidx.core:core-splashscreen:1.0.1")


    implementation("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")

    //implementaion von Json für typeconverter für Room
    implementation("com.google.code.gson:gson:2.10.1")

}