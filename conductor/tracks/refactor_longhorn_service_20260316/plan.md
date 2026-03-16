# Implementation Plan: Refactor LonghornService to Clean Architecture

## Phase 1: Infrastructure & Core Services (TDD) [checkpoint: 6f480f0]
This phase focuses on extracting low-level Kubernetes/Longhorn API logic and CRD management from `LonghornService`.

- [x] Task: Create `LonghornInfrastructureService` for CRD context management.
    - [x] Create tests for `LonghornInfrastructureService`.
    - [x] Implement `LonghornInfrastructureService` with the CRD context logic from `LonghornService`.
- [x] Task: Create `LonghornResourceRepository` (or Service) for low-level PVC/Namespace listing.
    - [x] Create tests for `LonghornResourceRepository`.
    - [x] Implement `LonghornResourceRepository` using `KubernetesClient`.
- [x] Task: Conductor - User Manual Verification 'Infrastructure & Core Services' (Protocol in workflow.md)

## Phase 2: Domain Layer - UseCases (TDD)
This phase implements the business logic as single-responsibility UseCase classes.

- [ ] Task: Implement `ListNamespacesUseCase`.
    - [ ] Create tests for `ListNamespacesUseCase`.
    - [ ] Implement `ListNamespacesUseCase` using `LonghornResourceRepository`.
- [ ] Task: Implement `ListPVCsUseCase`.
    - [ ] Create tests for `ListPVCsUseCase`.
    - [ ] Implement `ListPVCsUseCase` using `LonghornResourceRepository` and `LonghornSnapshotService`.
- [ ] Task: Implement `ListSnapshotsUseCase`.
    - [ ] Create tests for `ListSnapshotsUseCase`.
    - [ ] Implement `ListSnapshotsUseCase` using `LonghornInfrastructureService`.
- [ ] Task: Implement `ListBackupsUseCase`.
    - [ ] Create tests for `ListBackupsUseCase`.
    - [ ] Implement `ListBackupsUseCase` (currently a wrapper for snapshots).
- [ ] Task: Implement `RestoreSnapshotUseCase`.
    - [ ] Create tests for `RestoreSnapshotUseCase`.
    - [ ] Implement `RestoreSnapshotUseCase` with the restoration logic.
- [ ] Task: Conductor - User Manual Verification 'Domain Layer - UseCases' (Protocol in workflow.md)

## Phase 3: Call-Site Refactoring & Integration
Update the UI and Main application to use the new UseCases instead of the monolithic `LonghornService`.

- [ ] Task: Refactor `Main.kt` (Desktop) to inject and use UseCases.
- [ ] Task: Refactor `KhornApp.kt` to inject and use UseCases.
- [ ] Task: Refactor `NamespaceSelectionView.kt` to use `ListNamespacesUseCase`.
- [ ] Task: Refactor `PVCSelectionView.kt` to use `ListPVCsUseCase`.
- [ ] Task: Refactor `SnapshotBackupView.kt` to use `ListSnapshotsUseCase`, `ListBackupsUseCase`, and `RestoreSnapshotUseCase`.
- [ ] Task: Conductor - User Manual Verification 'Call-Site Refactoring & Integration' (Protocol in workflow.md)

## Phase 4: Cleanup & Final Verification
- [ ] Task: Remove legacy `LonghornService.kt` and `LonghornServiceTest.kt`.
- [ ] Task: Run full suite of unit and integration tests.
- [ ] Task: Conductor - User Manual Verification 'Cleanup & Final Verification' (Protocol in workflow.md)