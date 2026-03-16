plugins {
    kotlin("jvm") version "2.3.10"
    id("org.jetbrains.kotlin.multiplatform") version "2.3.10" apply false
    id("org.jetbrains.compose") version "1.7.3" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.10" apply false
    id("com.gradleup.shadow") version "9.3.2" apply false
    id("org.beryx.runtime") version "1.13.1" apply false
    id("org.springframework.boot") version "4.0.3" apply false
    id("io.spring.dependency-management") version "1.1.7" apply false
}

allprojects {
    group = "io.nilsonaguiar"
    version = "1.0.0"

    repositories {
        mavenCentral()
        google()
        maven { url = uri("https://maven.pkg.jetbrains.software/public") }
    }
}

subprojects {
    plugins.withId("org.jetbrains.kotlin.jvm") {
        configure<org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension> {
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
    plugins.withId("org.jetbrains.kotlin.multiplatform") {
        configure<org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension> {
            jvmToolchain(25)
        }
        // In multiplatform, standard dependencies are handled in sourceSets
        // But we can add it here if we want to share it across all sourceSets.
        // Usually commonMain is where we put common dependencies.
    }
}
