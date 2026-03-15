plugins {
    kotlin("jvm")
    application
}

application {
    mainClass.set("io.nilsonaguiar.longhorn.MainKt")
}

dependencies {
    implementation(project(":modules:common"))
    implementation(project(":modules:server"))
    implementation("com.github.ajalt.mordant:mordant-jvm:3.0.2")
    implementation("com.jakewharton.mosaic:mosaic-runtime:0.18.0")
    implementation("com.googlecode.lanterna:lanterna:3.1.1")
}
