# Track Specification: Refactor LonghornService with UseCase Patterns

## Overview
Refactor `LonghornService` into a Clean Architecture structure. This involves extracting logic into single-responsibility UseCase classes (Domain Layer) and specialized Infrastructure Services (Data/Infrastructure Layer).

## Functional Requirements
- **Extraction of Infrastructure Services:** Create specialized infrastructure services (e.g., `KubernetesClientService`, `CrdContextService`) to handle low-level Kubernetes/Longhorn API interactions.
- **Implementation of UseCases:** Create UseCase classes for each specific domain action:
    - `ListNamespacesUseCase`
    - `ListPVCsUseCase`
    - `ListSnapshotsUseCase`
    - `ListBackupsUseCase`
    - `RestoreSnapshotUseCase`
- **Call-Site Refactoring:** Update all existing callers to use the appropriate UseCase classes instead of `LonghornService`.
- **Service Removal:** Delete the original `LonghornService` after all functionality has been migrated.

## Non-Functional Requirements
- **Clean Architecture Adherence:** Logic should be decoupled from Spring-specific annotations in the Domain Layer (UseCases) where possible, or follow established project conventions for Clean Architecture in Kotlin/Spring Boot.
- **Test Coverage:** Maintain or exceed the existing test coverage for the refactored logic, focusing on testing UseCases in isolation.

## Acceptance Criteria
- [ ] Infrastructure services for API interaction are created.
- [ ] `ListNamespacesUseCase`, `ListPVCsUseCase`, `ListSnapshotsUseCase`, `ListBackupsUseCase`, and `RestoreSnapshotUseCase` are created and correctly implemented.
- [ ] `LonghornService` logic is fully migrated to the new UseCase and Infrastructure classes.
- [ ] Existing callers in UI and Main application are refactored to inject and use the specific UseCases.
- [ ] `LonghornService.kt` and `LonghornServiceTest.kt` are removed.
- [ ] No regressions in core functionality (Namespaces, PVCs, Snapshots, Backups, Restoration).

## Out of Scope
- Modifying UI components beyond their dependency injection points.
- Modifying `modules/common` data models.