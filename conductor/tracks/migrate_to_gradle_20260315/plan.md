# Implementation Plan: Migrate to Gradle with Java 25

## Phase 1: Preparation and Environment Setup [checkpoint: 4c6958b]

- [x] Task: Read current `pom.xml` to list all dependencies and build configurations.
- [x] Task: Initialize Gradle wrapper (`./gradlew wrapper --gradle-version 9.1 --distribution-type all`).
- [x] Task: Update `tech-stack.md` to reflect the move to Gradle 9.1 and Java 25.
- [x] Task: Conductor - User Manual Verification 'Preparation and Environment Setup' (Protocol in workflow.md)

## Phase 2: Build Implementation (Kotlin DSL) [checkpoint: e1640d0]

- [x] Task: Create a basic `build.gradle.kts` with project metadata and Kotlin 2.0.20/Java 25 settings.
- [x] Task: Migrate dependencies from `pom.xml` to `build.gradle.kts` (implementation, testImplementation, etc.).
- [x] Task: Configure the `application` plugin to run the main class (`io.nilsonaguiar.longhorn.MainKt`).
- [x] Task: Ensure resource filtering/management for any non-code assets.
- [x] Task: Conductor - User Manual Verification 'Build Implementation' (Protocol in workflow.md)

## Phase 3: Validation and Verification [checkpoint: c36ca36]

- [x] Task: Compile the project using Gradle (`./gradlew assemble`).
- [x] Task: Run all existing unit tests via Gradle (`./gradlew test`).
- [x] Task: Verify the application runs correctly using Gradle (`./gradlew run`).
- [x] Task: Conductor - User Manual Verification 'Validation and Verification' (Protocol in workflow.md)

## Phase 4: Cleanup and Finalization [checkpoint: 60551c5]

- [x] Task: Remove `pom.xml`, `mvnw`, `mvnw.cmd`, and `.mvn/` directory.
- [x] Task: Update `README.md` with Gradle-based setup and run instructions.
- [x] Task: Update project-wide scripts or CI if applicable.
- [x] Task: Conductor - User Manual Verification 'Cleanup and Finalization' (Protocol in workflow.md)
