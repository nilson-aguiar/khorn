plugins {
    kotlin("jvm") version "1.9.20"
    application
}

group = "io.nilsonaguiar"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    // Kubernetes client
    implementation("io.fabric8:kubernetes-client:6.9.2")
    
    // TUI library
    implementation("com.googlecode.lanterna:lanterna:3.1.1")
    
    // JSON processing
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.2")
    
    // Logging
    implementation("org.slf4j:slf4j-simple:2.0.9")
    
    // Kotlin coroutines for async operations
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("io.nilsonaguiar.longhorn.MainKt")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17)
}

