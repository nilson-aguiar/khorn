# Implementation Plan: convert_backend_to_spring_boot

## Phase 1: Spring Boot Dependency Management and Configuration
- [ ] Task: Update `build.gradle.kts` in `modules/server` to include Spring Boot 4.0.3 and related dependencies.
    - [ ] Add the Spring Boot Gradle plugin and dependency management plugin.
    - [ ] Include `spring-boot-starter-web` for RESTful support.
    - [ ] Ensure Kotlin integration with Spring Boot is configured.
- [ ] Task: Create the main Spring Boot application class (`Application.kt`).
    - [ ] Annotate with `@SpringBootApplication`.
    - [ ] Implement a simple smoke test controller.
- [ ] Task: Conductor - User Manual Verification 'Phase 1: Spring Boot Dependency Management and Configuration' (Protocol in workflow.md)

## Phase 2: Dependency Injection and Core Services
- [ ] Task: Migrate `LonghornService.kt` logic to a Spring-managed service.
    - [ ] Annotate with `@Service`.
    - [ ] Refactor to use constructor injection for the Kubernetes client.
- [ ] Task: Create a configuration bean for the Fabric8 Kubernetes Client.
    - [ ] Use `@Configuration` and `@Bean`.
    - [ ] Ensure the existing `kubeconfig` loading logic is maintained.
- [ ] Task: Implement unit tests for the migrated service.
    - [ ] Use `@SpringBootTest` or Mockito for mocking the Kubernetes client.
- [ ] Task: Conductor - User Manual Verification 'Phase 2: Dependency Injection and Core Services' (Protocol in workflow.md)

## Phase 3: REST Controller Implementation and Client Integration
- [ ] Task: Implement REST controllers for Longhorn operations.
    - [ ] Create endpoints for listing PVCs, snapshots, and backups.
    - [ ] Create endpoints for restore operations.
- [ ] Task: Update the desktop client (`modules/client-desktop`) to communicate with the new Spring Boot backend.
    - [ ] Replace direct service calls with HTTP requests if applicable (or maintain the current logic if the server remains in-process).
- [ ] Task: Perform end-to-end testing of the complete flow.
    - [ ] Verify PVC listing and snapshot/backup operations through the UI.
- [ ] Task: Conductor - User Manual Verification 'Phase 3: REST Controller Implementation and Client Integration' (Protocol in workflow.md)
