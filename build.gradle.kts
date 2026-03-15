plugins {
    kotlin("jvm") version "2.3.10"
    application
}

group = "io.nilsonaguiar"
version = "1.0.0"

repositories {
    mavenCentral()
    maven { url = uri("https://maven.google.com/") }
    maven { url = uri("https://maven.pkg.jetbrains.software/public") }
}

kotlin {
    jvmToolchain(25)
}

application {
    mainClass.set("io.nilsonaguiar.longhorn.MainKt")
}

dependencies {
    // Kubernetes client
    implementation("io.fabric8:kubernetes-client:6.9.2")

    // BouncyCastle
    implementation("org.bouncycastle:bcpkix-jdk18on:1.77")

    // Modern UI Stack (Mosaic disabled for now)
    // implementation("com.jakewharton.mosaic:mosaic-runtime-jvm:0.18.0")
    implementation("com.github.ajalt.mordant:mordant-jvm:3.0.2")

    // Legacy TUI library (to be removed)
    implementation("com.googlecode.lanterna:lanterna:3.1.1")

    // JSON processing
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.2")

    // Logging
    implementation("org.slf4j:slf4j-simple:2.0.9")

    // Kotlin coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.1")

    // Kotlin stdlib
    implementation(kotlin("stdlib"))
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            useKotlinTest("2.3.10")
        }
    }
}
