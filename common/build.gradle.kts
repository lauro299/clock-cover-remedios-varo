plugins {
    kotlin("multiplatform")
    id("org.jetbrains.compose")
    id("com.android.library")
    alias(libs.plugins.kspGoogle)
}

group = "com.example"
version = "1.0-SNAPSHOT"

ksp {
    arg("KOIN_CONFIG_CHECK", "true")
}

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
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation(libs.koinTest)
            }
        }

        val androidMain by getting {
            dependencies {
                api(libs.androidx.appcompat)
                api(libs.androidx.core)
                implementation(libs.ktor.jvm)
            }
        }

        val desktopMain by getting {
            dependencies {
                api(compose.preview)
                implementation(libs.ktor.jvm)
            }
        }

        val desktopTest by getting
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
    // add("kspDesktop", libs.koin.ksp)
}
