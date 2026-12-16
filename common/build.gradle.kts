plugins {
    id("java-library")
}

repositories {
    maven("https://maven.shedaniel.me/") // cloth-config repository
    mavenCentral()
}

dependencies {
    implementation("me.shedaniel.cloth:cloth-config:${rootProject.property("cloth_version")}") {
        exclude(group = "net.fabricmc.fabric-api")
    }

    implementation("com.electronwill.night-config:json:3.6.6")
}