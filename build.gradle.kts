plugins {
    kotlin("jvm") version "2.3.10" apply false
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
    apply(plugin = "java-library")

    extensions.configure<org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension> {
        jvmToolchain(25)
    }

    dependencies {
        "implementation"(kotlin("stdlib"))
        "implementation"("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.1")
        
        "testImplementation"(kotlin("test"))
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }
}

project(":modules:common") {
    dependencies {
        "api"("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.2")
    }
}

project(":modules:server") {
    dependencies {
        "api"(project(":modules:common"))
        "api"("io.fabric8:kubernetes-client:6.9.2")
        "api"("org.slf4j:slf4j-api:2.0.9")
        "implementation"("org.bouncycastle:bcpkix-jdk18on:1.77")
        "implementation"("org.slf4j:slf4j-simple:2.0.9")
    }
}

project(":modules:client") {
    apply(plugin = "application")

    extensions.configure<org.gradle.api.plugins.JavaApplication> {
        mainClass.set("io.nilsonaguiar.longhorn.MainKt")
    }

    dependencies {
        "implementation"(project(":modules:common"))
        "implementation"(project(":modules:server"))
        "implementation"("com.github.ajalt.mordant:mordant-jvm:3.0.2")
        "implementation"("com.googlecode.lanterna:lanterna:3.1.1")
    }
}
