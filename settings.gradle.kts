dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenCentral()
    }
}
pluginManagement {
    includeBuild("./build-plugin")
    plugins {
        val kotlinVersion: String =  providers.gradleProperty("kotlinVersion").get()
        kotlin("jvm") version kotlinVersion
        id("build-jvm")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"

}

rootProject.name = "marketplace_202608_ok"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
includeBuild("homework")
includeBuild("ExamProject")