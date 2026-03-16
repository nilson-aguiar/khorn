plugins {
    kotlin("jvm")
    id("org.springframework.boot")
    id("io.spring.dependency-management")
    kotlin("plugin.spring") version "2.3.10"
}

dependencies {
    api(project(":modules:common"))
    implementation("org.springframework.boot:spring-boot-starter-web")
    api("io.fabric8:kubernetes-client:6.9.2")
    implementation("org.bouncycastle:bcpkix-jdk18on:1.77")
    testImplementation("org.springframework.boot:spring-boot-starter-test") {
        exclude(group = "org.mockito", module = "mockito-core")
    }
    testImplementation("io.mockk:mockk:1.13.13")
    testImplementation("com.ninja-squad:springmockk:4.0.2")
    testImplementation("org.assertj:assertj-core:3.27.3")
}

springBoot {
    mainClass.set("io.nilsonaguiar.khorn.ApplicationKt")
}
