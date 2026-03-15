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
    implementation("com.jakewharton.mosaic:mosaic-runtime:0.18.0")
}
