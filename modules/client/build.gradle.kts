plugins {
    kotlin("jvm")
    application
    id("com.gradleup.shadow")
    id("org.beryx.runtime")
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.10"
}

application {
    mainClass.set("io.nilsonaguiar.khorn.MainKt")
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
    systemProperty("jline.terminal", "unix") // Example for JLine/Console apps
    jvmArgs("--enable-native-access=ALL-UNNAMED", "-Djdk.console=java.base")
}

//tasks.withType<JavaExec> {
//    standardInput = System.`in`
//    jvmArgs("--enable-native-access=ALL-UNNAMED", "-Djdk.console=java.base")
//}

dependencies {
    implementation(project(":modules:common"))
    implementation(project(":modules:server"))
    implementation(project(":modules:ui-common"))
    implementation("com.jakewharton.mosaic:mosaic-runtime:0.18.0")
    implementation("com.jakewharton.mosaic:mosaic-animation:0.18.0")
    testImplementation("com.jakewharton.mosaic:mosaic-testing:0.18.0")
}
