plugins {
    kotlin("jvm") apply false
}

group = "ru.otus.otuskotlin.homework"
version = "0.0.1"

subprojects{
    group = rootProject.group
    version = rootProject.version
    repositories{
        mavenCentral()
    }
}

repositories {
    mavenCentral()
}