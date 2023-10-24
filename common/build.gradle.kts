plugins {
    kotlin("multiplatform")
    id("org.jetbrains.compose")
    id("com.android.library")
    alias(libs.plugins.kspGoogle)
    alias(libs.plugins.kotlin.serialization)
    id("kotlin-parcelize")
}

group = "com.example"
version = "1.0-SNAPSHOT"

//ksp {
    //arg("KOIN_CONFIG_CHECK", "true")
//}

@OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
kotlin {
    androidTarget {
        compilations.all {
            kotlinOptions.jvmTarget = "11"
        }
    }
    jvm("desktop") {
        compilations.all {
            kotlinOptions.jvmTarget = "11"
        }
    }
    js(IR) {
        browser()
    }
    sourceSets {
        val commonMain by getting {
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
                implementation(libs.decompose.composeJetbrains)
                implementation(libs.decompose)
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
    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    defaultConfig {
        minSdk = 24
        targetSdk = 34
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
dependencies {
    add("kspCommonMainMetadata", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
    add("kspDesktop", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
    add("kspAndroid", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
    add("kspJs", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
    // add("kspDesktop", libs.koin.ksp)
}
