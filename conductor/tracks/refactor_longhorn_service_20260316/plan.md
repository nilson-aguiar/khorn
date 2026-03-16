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

## Phase 2: Domain Layer - UseCases (TDD) [checkpoint: d2c7182]
This phase implements the business logic as single-responsibility UseCase classes.

- [x] Task: Implement `ListNamespacesUseCase`.
    - [x] Create tests for `ListNamespacesUseCase`.
    - [x] Implement `ListNamespacesUseCase` using `LonghornResourceRepository`.
- [x] Task: Implement `ListPVCsUseCase`.
    - [x] Create tests for `ListPVCsUseCase`.
    - [x] Implement `ListPVCsUseCase` using `LonghornResourceRepository` and `ListSnapshotsUseCase`.
- [x] Task: Implement `ListSnapshotsUseCase`.
    - [x] Create tests for `ListSnapshotsUseCase`.
    - [x] Implement `ListSnapshotsUseCase` using `LonghornInfrastructureService`.
- [x] Task: Implement `ListBackupsUseCase`.
    - [x] Create tests for `ListBackupsUseCase`.
    - [x] Implement `ListBackupsUseCase` (currently a wrapper for snapshots).
- [x] Task: Implement `RestoreSnapshotUseCase`.
    - [x] Create tests for `RestoreSnapshotUseCase`.
    - [x] Implement `RestoreSnapshotUseCase` with the restoration logic.
- [x] Task: Conductor - User Manual Verification 'Domain Layer - UseCases' (Protocol in workflow.md)

## Phase 3: Call-Site Refactoring & Integration [checkpoint: 76b94ab]
Update the UI and Main application to use the new UseCases instead of the monolithic `LonghornService`.

- [x] Task: Refactor `Main.kt` (Desktop) to inject and use UseCases.
- [x] Task: Refactor `KhornApp.kt` to inject and use UseCases.
- [x] Task: Refactor `NamespaceSelectionView.kt` to use `ListNamespacesUseCase`.
- [x] Task: Refactor `PVCSelectionView.kt` to use `ListPVCsUseCase`.
- [x] Task: Refactor `SnapshotBackupView.kt` to use ListSnapshotsUseCase, ListBackupsUseCase, and RestoreSnapshotUseCase.
- [x] Task: Conductor - User Manual Verification 'Call-Site Refactoring & Integration' (Protocol in workflow.md)

## Phase 4: Cleanup & Final Verification [checkpoint: 5e1b8f2]
- [x] Task: Remove legacy `LonghornService.kt` and `LonghornServiceTest.kt`.
- [x] Task: Run full suite of unit and integration tests.
- [x] Task: Conductor - User Manual Verification 'Cleanup & Final Verification' (Protocol in workflow.md)