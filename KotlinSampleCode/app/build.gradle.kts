plugins {  // #1
    id("com.android.application")
    kotlin("android")
    kotlin("android.extensions")
    id("org.jetbrains.kotlin.plugin.noarg") version ("1.4.32")
    id("org.jetbrains.kotlin.plugin.allopen") version ("1.4.32")
}

noArg{
  invokeInitializers = true
    annotation("com.example.kotlin.Test")//注解的全路径，kotlin和java都可以
}

allOpen{
    annotation("com.example.kotlin.Test")
}


android {
    compileSdkVersion(30)  // #2
    buildToolsVersion("30.0.2")

    defaultConfig {
        applicationId = "com.bluelzy.kotlindsldemo"
        minSdkVersion(21)
        targetSdkVersion(30)
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        getByName("release") {   // #3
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
}
dependencies {
    implementation(
        fileTree(  // #4
            mapOf(
                "dir" to "libs", "include" to listOf("*.jar")

            )
        )
    )
    implementation(
        kotlin(
            "stdlib-jdk7",//kotlin 的版本
            org.jetbrains.kotlin.config.KotlinCompilerVersion.VERSION
        )
    )
    implementation(project(":mylibrary"))
    implementation("com.squareup.retrofit2:retrofit:2.6.2")
    implementation("com.squareup.retrofit2:converter-gson:2.6.2")
    implementation("com.google.code.gson:gson:2.8.1")
    implementation("androidx.core:core-ktx:1.2.0")
    implementation("androidx.appcompat:appcompat:1.1.0")
    implementation("androidx.constraintlayout:constraintlayout:1.1.3")
    testImplementation("junit:junit:4.12")
    androidTestImplementation("androidx.test.ext:junit:1.1.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.2.0")

    implementation ("com.google.code.gson:gson:2.8.1")

}


