dependencyResolutionManagement {
    versionCatalogs {
        create("libs1") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
    @Suppress("UnstableApiUsage")
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}
pluginManagement {
    includeBuild("../build-plugin")
    plugins {
        val kotlinVersion: String =  providers.gradleProperty("kotlinVersion").get()
        kotlin("jvm") version kotlinVersion
        id("build-jvm")
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
include(":marketplace-project")
rootProject.name = "ExamProject"