plugins {
    `kotlin-dsl`
    application
    kotlin("jvm")
}

application {
    mainClass = "ru.project.app.MainKt"
}
kotlin {
    jvmToolchain(25)
}

dependencies {
    // Add a dependency on the Kotlin Gradle plugin, so that convention plugins can apply it.
    implementation(libs1.kotlinGradlePlugin)
    implementation("org.jetbrains.kotlin:kotlin-stdlib")

}
repositories {
    mavenCentral()
}