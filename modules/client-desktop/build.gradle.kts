plugins {
    kotlin("jvm")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    implementation(project(":modules:common"))
    implementation(project(":modules:server"))
    implementation(project(":modules:ui-common"))
    implementation("org.springframework.boot:spring-boot-starter")
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
}

compose.desktop {
    application {
        mainClass = "io.nilsonaguiar.khorn.MainKt"

        nativeDistributions {
            targetFormats(
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Dmg,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Pkg,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Deb,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Rpm,
            )
            packageName = "khorn"
            packageVersion = "1.0.0"
            description = "khorn - A Longhorn TUI/Desktop Client"
            copyright = "© 2026 Nilson Aguiar"
            vendor = "Nilson Aguiar"

            linux {
                shortcut = true
                packageName = "khorn"
                appCategory = "Utility"
                menuGroup = "Utility"
            }

            macOS {
                bundleID = "io.nilsonaguiar.khorn"
                packageName = "khorn"
                dockName = "khorn"
            }
        }
    }
}
