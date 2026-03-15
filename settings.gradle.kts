pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "khorn"

//include("modules:client")
include("modules:server")
include("modules:common")
include("modules:ui-common")
include("modules:client-desktop")
