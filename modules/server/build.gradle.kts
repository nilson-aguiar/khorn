plugins {
    kotlin("jvm")
    `java-library`
}

dependencies {
    api(project(":modules:common"))
    api("io.fabric8:kubernetes-client:6.9.2")
    api("org.slf4j:slf4j-api:2.0.9")
    implementation("org.bouncycastle:bcpkix-jdk18on:1.77")
    implementation("org.slf4j:slf4j-simple:2.0.9")
}
