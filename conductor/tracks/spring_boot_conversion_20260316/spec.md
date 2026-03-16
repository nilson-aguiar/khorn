# Track Specification: convert_backend_to_spring_boot

## Overview
The goal of this track is to migrate the existing `modules/server` from a standalone Kotlin application to a Spring Boot-based backend. This migration aims to standardize the backend development, improve dependency management, and leverage the Spring Boot ecosystem for easier testing and future expansions.

## Functional Requirements
- **Spring Boot 4.0.3 Integration:** The backend will be refactored to use Spring Boot 4.0.3, ensuring compatibility with JVM 25.
- **Spring Web (MVC):** Implement RESTful endpoints using Spring Web (MVC) for communication between the desktop client and the server.
- **Fabric8 Kubernetes Client as a Bean:** The existing Fabric8 Kubernetes Client (6.9.2) will be integrated as a Spring-managed Bean, preserving the current cluster interaction logic.
- **Service Layer Migration:** Migrate existing logic from `LonghornService.kt` to Spring-managed Services.

## Non-Functional Requirements
- **JVM 25 Compatibility:** All Spring Boot configurations must support JVM 25.
- **Kotlin 2.3.10 Support:** Ensure seamless integration with the existing Kotlin version and its compiler features.
- **Performance:** Maintain the current performance levels for Longhorn resource browsing and operations.

## Acceptance Criteria
- [ ] The `modules/server` successfully builds and runs as a Spring Boot application.
- [ ] All existing features (PVC browsing, snapshot/backup management) are functional.
- [ ] Unit tests for the new Spring-managed components pass.
- [ ] The desktop client can successfully communicate with the new Spring Boot-based backend.

## Out of Scope
- Migrating the Kubernetes client to Spring Cloud Kubernetes.
- Introduction of reactive programming (WebFlux).
- Significant changes to the core business logic of Longhorn interaction, except for those required for Spring integration.
