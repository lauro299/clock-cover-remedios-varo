import com.android.build.api.dsl.CommonExtension
import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
    alias(libs.plugins.koin.compiler)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.kotest)
    alias(libs.plugins.ksp)
}

//ksp {
//arg("KOIN_CONFIG_CHECK", "true")
//}

kotlin {
    sourceSets.all {
        languageSettings.enableLanguageFeature("ExplicitBackingFields")
    }

    androidLibrary {
        namespace = "org.example.common.library"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        withHostTestBuilder {
        }

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }

        androidResources {
            enable = true
        }
        compilerOptions{
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }



   /* listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }*/

    jvm()

    /*js {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }*/

    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.activity.compose)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            // Koin
            implementation(libs.koin.core)
            implementation(libs.koin.annotations)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.koin.compose.viewmodel.navigation)
            // Navigation 3
            implementation(libs.jetbrains.navigation3.ui)
            implementation(libs.jetbrains.material3.adaptiveNavigation3)
            implementation(libs.jetbrains.lifecycle.viewmodelNavigation3)
            // Serialization
            implementation(libs.kotlinx.serialization.json)
            // Icons
            implementation(libs.compose.material.icons.extended)
            // Adaptative navigation bottom
            implementation(libs.material3.adaptive.navigation.suite)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotest.framework.engine)
            implementation(libs.kotest.assertions.core)
            implementation(libs.kotlinx.coroutines.test)
        }
        jvmMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutinesSwing)
        }
        jvmTest.dependencies {
            implementation(libs.kotest.runner.junit5)
        }
    }
}

/*androidLibrary {
    namespace = "org.example.project"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.example.project"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}*/

dependencies {
    //debugImplementation(libs.compose.uiTooling)
    //add(ksp(libs.androidx.ksp))
    androidRuntimeClasspath(libs.compose.uiTooling)
}

compose.desktop {
    application {
        mainClass = "com.example.proyect.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "com.example"
            packageVersion = "1.0.0"
        }
    }
}

tasks.named<Test>("jvmTest") {
    useJUnitPlatform()
    filter {
        isFailOnNoMatchingTests = false
    }
}
//@OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
//kotlin {
//    jvmToolchain(17)
//    kotlin.applyDefaultHierarchyTemplate()
//    androidTarget()
//    jvm("desktop")
//    js{
//        browser()
//    }
//    //wasmJs()
//    sourceSets {
//        val commonMain by getting {
//            kotlin.srcDir("build/generated/ksp/metadata/commonMain/kotlin")
//            dependencies {
//                api(compose.runtime)
//                api(compose.ui)
//                api(compose.foundation)
//                api(compose.materialIconsExtended)
//                api(compose.material3)
//                //implementation(libs.ktor.core)
//                //implementation(libs.koinCore)
//                //implementation(libs.koinAnnotations)
//                //api(libs.koinCompose)
//                //api(libs.kotlin.serialization.json)
//            }
//        }
//
//        val commonTest by getting {
//            dependencies {
//                //implementation(kotlin("test"))
//                //implementation(libs.koinTest)
//                //implementation(compose.uiTest)
//                //implementation(libs.test.kotesFrameWork)
//                //implementation(libs.test.kotestExtension.koin)
//            }
//        }
//
//        val androidMain by getting {
//            dependencies {
//                //api(libs.androidx.appcompat)
//                //api(libs.androidx.core)
//                //implementation(libs.ktor.jvm)
//            }
//        }
//
//        val desktopMain by getting {
//            dependencies {
//                //api(compose.preview)
//                //implementation(libs.ktor.jvm)
//            }
//        }
//
//        val desktopTest by getting{
//            dependencies{
//                //implementation("io.kotest:kotest-runner-junit5:5.8.1")
//                ////implementation("io.kotest:kotest-runner-junit5:"
//                //implementation(compose.desktop.currentOs)
//                //implementation("org.jetbrains.kotlin:kotlin-reflect:2.0.0")
//            }
//        }
//
//        //val jsMain by getting
//
//        //val wasmJsMain by getting
//    }
//
//    explicitApi()
//}
//
//android {
//    compileSdk = libs.versions.android.compileSdkVersion.get().toInt()
//    namespace = "com.kmptemplate.common.android"
//    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
//    defaultConfig {
//        minSdk = 24
//        targetSdk = libs.versions.android.compileSdkVersion.get().toInt()
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_17
//        targetCompatibility = JavaVersion.VERSION_17
//    }
//}
//dependencies {
//    add("kspCommonMainMetadata", libs.koinKspCompiler)
//    /*add("kspDesktop", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
//    add("kspAndroid", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")
//    add("kspJs", "io.insert-koin:koin-ksp-compiler:${libs.versions.koinKsp.get()}")*/
//    // add("kspDesktop", libs.koin.ksp)
//}
//
//// WORKAROUND: ADD this dependsOn("kspCommonMainKotlinMetadata") instead of above dependencies
///*tasks.withType<KotlinCompile<*>>().configureEach {
//    if (name != "kspCommonMainKotlinMetadata") {
//        dependsOn("kspCommonMainKotlinMetadata")
//    }
//}
//afterEvaluate {
//    tasks.filter {
//        it.name.contains("SourcesJar", true)
//    }?.forEach {
//        println("SourceJarTask====>${it.name}")
//        it.dependsOn("kspCommonMainKotlinMetadata")
//    }
//}*/
//
//tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().all {
//    if (name != "kspCommonMainKotlinMetadata") {
//        dependsOn("kspCommonMainKotlinMetadata")
//    }
//}
