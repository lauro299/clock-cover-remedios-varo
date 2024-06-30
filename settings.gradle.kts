pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

rootProject.name = "template-kmp"

include(":android")
include(":desktop")
//include(":jsApp")
include(":common")
