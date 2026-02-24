@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

import com.android.build.api.dsl.CommonExtension
import org.gradle.kotlin.dsl.androidComponents
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.libs
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import kotlin.apply

plugins {
    alias(libs.plugins.androidApplication)
    //alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeCompiler)
}
kotlin{
    android{
        compileSdk =  libs.versions.android.compileSdk.get().toInt()
        namespace = "com.example.androidapp"
        defaultConfig{
            minSdk =  libs.versions.android.minSdk.get().toInt()
        }
    }
    compilerOptions {
        freeCompilerArgs.add("-Xskip-prerelease-check") //let publish with pre-release class
    }
    /*androidComponents {
        onVariants{ variant ->
            val artifacts = variant.artifacts
        }
    }*/
    dependencies{
        implementation(projects.composeApp)
        implementation(libs.androidx.core.ktx)
        implementation(libs.androidx.activity.compose)
    }
}

val commonExtension: CommonExtension = extensions.getByType<CommonExtension>()
commonExtension.apply {
    defaultConfig.apply {
        minSdk{
            version = release(28)
        }
    }
}
/*kotlin {
    compilerOptions {
        languageVersion = org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_2_3
    }
}*/
/*kotlin {
    dependencies {
        implementation(projects.composeApp)
        implementation(libs.androidx.core.ktx)
        implementation(libs.androidx.activity.compose)
        implementation(libs.androidx.lifecycle.runtimeCompose)
        implementation(libs.compose.ui)
        implementation(libs.compose.uiToolingPreview)
        implementation(libs.compose.material3)
        implementation(libs.compose.runtime)
        testImplementation(libs.junit)
        androidTestImplementation(libs.androidx.testExt.junit)
        androidTestImplementation(libs.androidx.espresso.core)
        testImplementation(libs.kotlinx.coroutinesSwing)
    }
}*/


/*
configure<ApplicationExtension> {
    namespace = "com.example.androidapp"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.example.androidapp"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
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
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    sourceSets.named("main") {
        kotlin.directories += "additionalSourceDirectory/kotlin"

    }
    dependencies{
        /
    }
}
*/