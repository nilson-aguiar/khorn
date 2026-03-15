plugins {
    kotlin("jvm")
    application
    id("org.jetbrains.compose")
    kotlin("plugin.compose") version "2.3.10"
    id("com.gradleup.shadow")
    id("org.beryx.runtime")
}

application {
    mainClass.set("io.nilsonaguiar.khorn.MainKt")
}


tasks.withType<JavaExec> {
    standardInput = System.`in`
    jvmArgs("--enable-native-access=ALL-UNNAMED", "-Djdk.console=java.base")
}

dependencies {
    implementation(project(":modules:common"))
    implementation(project(":modules:server"))
    implementation("com.jakewharton.mosaic:mosaic-runtime:0.18.0")
    testImplementation("com.jakewharton.mosaic:mosaic-testing:0.18.0")

    implementation(compose.desktop.currentOs)
    implementation(compose.runtime)
    implementation(compose.foundation)
    implementation(compose.material)
    @OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
    testImplementation(compose.uiTest)
}
