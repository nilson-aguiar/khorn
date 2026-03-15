# Implementation Plan: Desktop Client and CMP Migration

## Phase 1: Architectural Refactoring & Project Setup [checkpoint: 2d44af9]
- [x] Task: Project-wide Configuration
    - [x] Update `settings.gradle.kts` to include `modules/ui-common` and `modules/client-desktop`.
    - [x] Update root `build.gradle.kts` with Compose Multiplatform (CMP) plugins and versioning.
- [x] Task: Create `modules/ui-common` Module
    - [x] Initialize `modules/ui-common/build.gradle.kts` with CMP configuration.
    - [x] Migrate `GlobalUIState.kt`, `Screen.kt`, and `Navigation.kt` (if applicable) from `modules/client` to `modules/ui-common`.
    - [x] Implement unit tests for the shared navigation logic in `modules/ui-common`.
- [x] Task: Refactor `modules/client` (TUI) to use `ui-common`
    - [x] Update `modules/client/build.gradle.kts` to depend on `modules/ui-common`.
    - [x] Refactor `Khorn.kt` to use the migrated UI state and navigation from `modules/ui-common`.
- [x] Task: Conductor - User Manual Verification 'Architectural Refactoring & Project Setup' (Protocol in workflow.md)

## Phase 2: Desktop Client Foundation [checkpoint: 0b825f6]
- [x] Task: Create `modules/client-desktop` Module
    - [x] Initialize `modules/client-desktop/build.gradle.kts` with Compose for Desktop configuration.
    - [x] Implement a basic "Hello World" Desktop application to verify the setup.
- [x] Task: Implement TUI-like Theme & Shared Components
    - [x] Define a custom `KhornTheme` in `modules/ui-common` with terminal-inspired colors and typography.
    - [x] Create base UI components (e.g., `KhornText`, `KhornButton`, `KhornSurface`) in `modules/ui-common` that mimic the TUI aesthetic.
    - [x] Write unit tests to verify the theme's color palette and component styling.
- [x] Task: Desktop Application Entry Point
    - [x] Implement `Main.kt` in `modules/client-desktop` that initializes the Desktop window and the shared UI.
- [x] Task: Conductor - User Manual Verification 'Desktop Client Foundation' (Protocol in workflow.md)
# Implementation Plan: Desktop Client and CMP Migration

## Phase 3: Desktop Screen Implementation & Feature Parity [checkpoint: 9a99b85]
- [x] Task: Main Menu & Namespace Selection (Desktop)
    - [x] Write unit tests for `MainMenuView` and `NamespaceSelectionView` logic.
    - [x] Implement these views in `modules/client-desktop` using shared components. (Implemented in `ui-common` for sharing).
- [x] Task: PVC Selection & Snapshot/Backup Management (Desktop)
    - [x] Write unit tests for `PVCSelectionView` and `SnapshotBackupView` logic.
    - [x] Implement these views in `modules/client-desktop`.
- [x] Task: Guided Restore Workflow (Desktop)
    - [x] Write unit tests/integration tests for the full restore flow in `RestoreSnapshotView`.
    - [x] Implement the `RestoreSnapshotView` in `modules/client-desktop`.
- [x] Task: Conductor - User Manual Verification 'Desktop Screen Implementation & Feature Parity' (Protocol in workflow.md)

## Phase 4: Platform Packaging & Final Polish [checkpoint: 67a1511]
- [x] Task: Packaging Configuration
    - [x] Configure `compose.desktop.nativeDistributions` in `modules/client-desktop/build.gradle.kts` for macOS and Linux.
- [x] Task: Final Verification & Polish
    - [x] Perform a full walkthrough of all features on both macOS and Linux.
    - [x] Refine the TUI-like aesthetic and address any platform-specific UI issues.
- [x] Task: Conductor - User Manual Verification 'Platform Packaging & Final Polish' (Protocol in workflow.md)
