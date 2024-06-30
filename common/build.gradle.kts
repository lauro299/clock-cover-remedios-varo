import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinCompile
import org.jetbrains.kotlin.gradle.tasks.KotlinCompilationTask

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kspGoogle)
    alias(libs.plugins.kotlin.serialization)
    id("com.android.library")
    //id("kotlin-parcelize")
}

group = "com.example"
version = "1.0-SNAPSHOT"

//ksp {
    //arg("KOIN_CONFIG_CHECK", "true")
//}

@OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
kotlin {
    jvmToolchain(17)
    kotlin.applyDefaultHierarchyTemplate()
    //targetHierarchy.default()
    androidTarget()
    jvm("desktop")
    js(IR) {
        browser()
        binaries.executable()
    }
    sourceSets {
        val commonMain by getting {
            kotlin.srcDir("build/generated/ksp/metadata/commonMain/kotlin")
            dependencies {
                api(compose.runtime)
                api(compose.ui)
                api(compose.foundation)
                api(compose.materialIconsExtended)
                api(compose.material3)
                implementation(libs.ktor.core)
                implementation(libs.koinCore)
                implementation(libs.koinAnnotations)
                api(libs.koinCompose)
                api(libs.decompose)
                api(libs.decompose.router)
                api(libs.lifecycle.essentlyArkivanov)
                api(libs.decompose.composeJetbrains)
                api(libs.kotlin.serialization.json)
                api(libs.compose.material3WindowSize)
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation(libs.koinTest)
                //implementation(compose("org.jetbrains.compose.ui:ui-test-junit4"))
                //implementation(compose.desktop.uiTestJUnit4)
                //implementation(compose.desktop.currentOs)
            }
        }

        val androidMain by getting {
            dependencies {
                api(libs.androidx.appcompat)
                api(libs.androidx.core)
                implementation(libs.ktor.jvm)
                //implementation(libs.decompose.composeJetbrains)
                //implementation(libs.decompose)
            }
        }

        val desktopMain by getting {
            dependencies {
                api(compose.preview)
                implementation(libs.ktor.jvm)
            }
        }

        val desktopTest by getting

        val jsMain by getting {
            dependencies {
                api(compose.html.core)
                implementation(libs.decompose)
                implementation(libs.decompose.router)
            }
        }
    }

    explicitApi()
}

android {
    compileSdk = 34
    namespace = "com.kmptemplate.common.android"
    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    defaultConfig {
        minSdk = 24
        targetSdk = 34
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
dependencies {
    add("kspCommonMainMetadata", libs.koinKspCompiler)
    /*add("kspDesktop", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
    add("kspAndroid", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
    add("kspJs", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")*/
    // add("kspDesktop", libs.koin.ksp)
}

// WORKAROUND: ADD this dependsOn("kspCommonMainKotlinMetadata") instead of above dependencies
/*tasks.withType<KotlinCompile<*>>().configureEach {
    if (name != "kspCommonMainKotlinMetadata") {
        dependsOn("kspCommonMainKotlinMetadata")
    }
}
afterEvaluate {
    tasks.filter {
        it.name.contains("SourcesJar", true)
    }?.forEach {
        println("SourceJarTask====>${it.name}")
        it.dependsOn("kspCommonMainKotlinMetadata")
    }
}*/

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().all {
    if (name != "kspCommonMainKotlinMetadata") {
        dependsOn("kspCommonMainKotlinMetadata")
    }
}