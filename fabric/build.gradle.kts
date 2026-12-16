import org.gradle.api.tasks.bundling.Jar
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.plugins.quality.Checkstyle

plugins {
    id("fabric-loom") version "1.17-SNAPSHOT"
    id("com.gradleup.shadow") version "9.6.1"
}

val shadowCommon by configurations.creating


loom {
    accessWidenerPath.set(
        layout.projectDirectory.file(
            "src/main/resources/betterf3.accesswidener"
        )
    )
}

repositories {
    maven("https://maven.terraformersmc.com/")  // Repository for mod menu
    maven("https://maven.shedaniel.me/")
    mavenCentral()  // Repository for cloth-config
}

dependencies {
    // Fabric
    modImplementation("net.fabricmc:fabric-loader:${rootProject.property("fabric_loader_version")}")
    modApi("net.fabricmc.fabric-api:fabric-api:${rootProject.property("fabric_api_version")}")


    //Minecraft
    minecraft("com.mojang:minecraft:${rootProject.property("minecraft_version")}")
    mappings(loom.officialMojangMappings())

    // Cloth Config
    modImplementation("me.shedaniel.cloth:cloth-config-fabric:${project.property("cloth_version")}") {
        exclude(module = "fabric-api")
    }
    include("me.shedaniel.cloth:cloth-config-fabric:${project.property("cloth_version")}")

    // Mod Menu
    modImplementation("com.terraformersmc:modmenu:${project.property("modmenu_version")}") {
        exclude(module = "fabric-api")
    }

    // Fabric Resource Loader
    modImplementation(
        fabricApi.module(
            "fabric-resource-loader-v1",
            rootProject.property("fabric_api_version").toString()
        )
    )

    // Night Config
    implementation("com.electronwill.night-config:json:3.6.6")
    shadowCommon("com.electronwill.night-config:json:3.6.6")

    // JSR305
    compileOnly("com.google.code.findbugs:jsr305:3.0.2")

    // Common module
    implementation(project(":common"))
    include(project(":common"))

    compileOnly("com.google.errorprone:error_prone_annotations:2.41.0")
}

tasks.processResources {
    // Replaces the version in fabric.mod.json
    inputs.property("version", project.version)

    filesMatching("fabric.mod.json") {
        expand("version" to project.version)
    }
}

tasks.withType<Checkstyle>().configureEach {
    enabled = false
}

tasks.shadowJar {
    configurations = listOf(shadowCommon)

    archiveClassifier.set("dev-shadow")

    relocate(
        "com.electronwill.nightconfig",
        "me.cominixo.betterf3.libs.nightconfig"
    )
}

tasks.remapJar {
    inputFile.set(tasks.shadowJar.flatMap { it.archiveFile })
    dependsOn(tasks.shadowJar)

    archiveClassifier.set(
        "Fabric-${rootProject.property("minecraft_version")}"
    )

    from(rootProject.file("LICENSE.txt"))
}

tasks.jar {
    archiveClassifier.set("dev")
}

java {
    withSourcesJar()
}

tasks.named<Jar>("sourcesJar") {
    dependsOn(project(":common").tasks.named("sourcesJar"))
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
}


