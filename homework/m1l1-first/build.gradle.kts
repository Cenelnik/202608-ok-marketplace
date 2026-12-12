plugins {
    `kotlin-dsl`
    kotlin("jvm")
    application
}

dependencies{
    implementation(kotlin("stdlib-jdk8"))
    testImplementation(kotlin("test"))
}
application {
    mainClass = "ru.otus.otuskotlin.homework.m1l1.MainKt"
}
kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}
tasks{
    build{
        doFirst {
            println("building m1l1")
        }
        doLast {
            println("build m1l1 was completed")
        }
    }
}