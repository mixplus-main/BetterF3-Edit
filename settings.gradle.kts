rootProject.name = "BetterF3" // Sets project name

pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")// Fabric Maven Repository
        maven("https://maven.architectury.dev/")
        gradlePluginPortal() // Gradle Plugin Repository
    }

    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "fabric-loom") {
                useModule(
                    "net.fabricmc:fabric-loom:${requested.version}"
                )
            }
        }
    }
}

include("common") // Common directory
include("fabric") // Fabric directory
