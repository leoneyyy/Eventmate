import org.gradle.kotlin.dsl.testImplementation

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

    testOptions {
        unitTests.isReturnDefaultValues = true // Wichtig für einige Android-Klassen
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
    testImplementation("junit:junit:4.13.2")
// Mockito Kern
    testImplementation("org.mockito:mockito-core:5.12.0")
// Für das Mocken von finalen Klassen/Kotlin (wenn dein Repository in Kotlin ist)
    testImplementation("org.mockito:mockito-inline:5.2.0")
// Absolute Pflicht für LiveData und ViewModel Tests
    testImplementation("androidx.arch.core:core-testing:2.2.0")
// Wenn du Koroutinen verwendest
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.1")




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