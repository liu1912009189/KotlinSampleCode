// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
   val kotlin_version by extra("1.4.32")
    repositories {
        google()
        mavenCentral()
        jcenter()
    }
    dependencies {
        classpath ("com.android.tools.build:gradle:4.1.3")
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
        jcenter()
    }
}

tasks.register("clean",Delete::class){
    delete (rootProject.buildDir)
}

task("hello"){
    group = "H"
    println("hahah I am coming")
    doLast{
        println("do last$group" )
    }
}