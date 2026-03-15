plugins {
    kotlin("jvm") version "2.3.10"
}

allprojects {
    group = "io.nilsonaguiar"
    version = "1.0.0"

    repositories {
        mavenCentral()
        maven { url = uri("https://maven.google.com/") }
        maven { url = uri("https://maven.pkg.jetbrains.software/public") }
    }
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")

    kotlin {
        jvmToolchain(25)
    }

    dependencies {
        implementation(kotlin("stdlib"))
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.1")
        testImplementation(kotlin("test"))
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }
}
