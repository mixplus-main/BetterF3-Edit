import org.gradle.api.tasks.compile.JavaCompile

plugins {
    id("net.kyori.indra") version "4.1.0" // Uses Indra plugin
    id("net.kyori.indra.git") version "3.2.0" // Uses Indra Git plugin
    id("net.kyori.indra.checkstyle") version "3.2.0" // Uses Indra Checkstyle plugin
}

subprojects {
    tasks.withType<JavaCompile>().configureEach {
        options.compilerArgs.add("-Xlint:-this-escape")
    }

    plugins.withId("java") {
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(21))
            }
        }

        tasks.withType<JavaCompile>().configureEach {
            options.release.set(21)
        }
    }
}

allprojects {
    apply(plugin = "java")
    apply(plugin = "maven-publish")
    apply(plugin = "net.kyori.indra") // Applies Indra to all projects
    apply(plugin = "net.kyori.indra.git") // Applies Indra Git to all projects
    apply(plugin = "net.kyori.indra.checkstyle") // Applies Indra Checkstyle to all projects

    base {
        archivesName.set(rootProject.property("archives_base_name").toString())
    }// sets the archive name from gradle.properties
    version = rootProject.property("mod_version")!! // sets the version from gradle.properties
    group = rootProject.property("maven_group")!! // sets the maven group from gradle.properties
    indra {
        mitLicense()
        checkstyle("11.1.0")
        javaVersions {
            target(21) // 1.20.1 now uses Java 21
            testWith(21)
        }
    }

    extensions.configure<BasePluginExtension> {
        archivesName.set(
            rootProject.property("archives_base_name").toString()
        )
    }

    extensions.configure<JavaPluginExtension> {
        withSourcesJar()
    }

    tasks.named<JavaCompile>("compileJava") {
        options.compilerArgs.add("-Xlint:-processing")
    }

}
