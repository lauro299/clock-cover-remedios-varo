enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
rootProject.name = "template-kmp"

pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

//include(":wasmJsApp")
//include(":jsApp")
include(":library")
include(":androidapp")
include(":desktopApp")
