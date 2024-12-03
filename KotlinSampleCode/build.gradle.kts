// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
   val kotlin_version by extra("2.0.0")

    repositories {
        google()
        mavenCentral()

    }
    dependencies {
        classpath ("com.android.tools.build:gradle:8.3.2")
        classpath ("org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlin_version")
        classpath ("org.jetbrains.kotlin:kotlin-serialization:$kotlin_version")
        // NOTE: Do not place your application dependenciges here; they belong
        // in the individual module build.gradle files
    }
}



allprojects {
    repositories {
        maven("https://maven.aliyun.com/repository/central")
        google()
        mavenCentral()

    }
}

tasks.register("clean", Delete::class.java){
    delete (rootProject.buildDir)
}

task("hello"){
    group = "H"
    println("hahah I am coming")
    doLast{
        println("do last$group" )
    }
}