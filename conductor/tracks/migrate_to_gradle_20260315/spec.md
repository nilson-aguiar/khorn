# Specification: Migrate to Gradle with Java 25

## Overview
This track involves migrating the Longhorn TUI build system from Maven to Gradle and upgrading the project to Java 25. The goal is to modernize the build process, leverage better dependency management, and prepare the project for future JVM features.

## Functional Requirements
- Implement Gradle using the Kotlin DSL (`build.gradle.kts`).
- Configure the build for Kotlin 2.0.20 and Java 25.
- Migrate all Maven dependencies to Gradle (Fabric8, Mosaic, Mordant, Jackson, etc.).
- Ensure the application can be compiled, tested, and executed using Gradle tasks.
- Remove the `pom.xml` and Maven-related configuration files (clean switch).

## Non-Functional Requirements
- **Performance:** Gradle should offer faster build and test execution compared to Maven.
- **Maintainability:** Use modern Gradle practices.

## Acceptance Criteria
1. `build.gradle.kts` exists and correctly defines the project structure.
2. The project compiles successfully using `./gradlew assemble`.
3. All unit tests pass when running `./gradlew test`.
4. The application can be started using a Gradle task (e.g., `./gradlew run`).
5. `pom.xml` and `.mvn/` are removed.
6. `README.md` is updated with Gradle instructions.

## Out of Scope
- Major architectural refactoring (focus is on the build system).
- Adding new features during the migration.
