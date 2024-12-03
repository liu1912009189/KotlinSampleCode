import org.apache.tools.ant.util.JavaEnvUtils.VERSION_1_8


plugins {  // #1
    id("com.android.application")
    kotlin("android")
    id("kotlin-kapt")
    id("org.jetbrains.kotlin.plugin.noarg") version ("2.0.0")
    id("org.jetbrains.kotlin.plugin.allopen") version ("2.0.0")
    id("kotlin-android")
    id("kotlinx-serialization")

}

noArg{
  invokeInitializers = false//默认 fasse，ture 则表示是否执行 init块代码
    annotation("com.example.kotlin.Test")//注解的全路径，kotlin和java都可以
}

allOpen{
    annotation("com.example.kotlin.Test")
}


android {
    namespace = "com.example.myapplication"
    compileSdkVersion(30)  // #2
    buildToolsVersion("30.0.2")

    defaultConfig {
        applicationId = "com.bluelzy.kotlindsldemo"
        minSdk = 21
        targetSdk = 33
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

   kotlinOptions{
       jvmTarget = "17"
   }


    buildFeatures {
        viewBinding = true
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
//    kapt ("org.jetbrains.kotlinx:kotlinx-metadata-jvm:0.4.2")
//    implementation ("org.jetbrains.kotlin:kotlin-reflect:1.4.32")
    implementation(project(":mylibrary"))
    implementation("com.squareup.retrofit2:retrofit:2.6.2")
    implementation("com.squareup.retrofit2:converter-gson:2.6.2")
    implementation("com.google.code.gson:gson:2.8.1")
    implementation("androidx.core:core-ktx:1.2.0")
    implementation("androidx.appcompat:appcompat:1.1.0")
    implementation("androidx.constraintlayout:constraintlayout:1.1.3")
    testImplementation("junit:junit:4.12")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    implementation ("com.google.code.gson:gson:2.8.1")
    implementation("com.squareup.moshi:moshi:1.11.0")//必须依赖
    //moshi版本，AGP版本，以及当前 kotlin版本三者之间版本需要兼容
    //使用 moshi 来解析 json 有两种方式 1.反射 (大概会增加 2.5M反射库) 2.通过注解然后生成代码，都可以视情况选择
    implementation("com.squareup.moshi:moshi-kotlin:1.8.0") //反射  for KotlinJsonAdapterFactory
    annotationProcessor("com.squareup.moshi:moshi-kotlin-codegen:1.11.0")//需要在bean对象上使用注解@JsonClass(generateAdapter=true)

    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.3.0")

}


