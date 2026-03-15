# Specification: Migrate TUI to Jetpack Compose

## Overview
This track involves migrating the existing Lanterna-based Terminal User Interface (TUI) to a modern, Jetpack Compose-powered architecture using the Mosaic framework. The goal is to improve code maintainability, enhance UI responsiveness, and leverage a declarative UI paradigm for terminal applications.

## Functional Requirements
- **Presentation Layer Only:** Focus on migrating the UI components in `modules/client/src/main/kotlin/io/nilsonaguiar/longhorn/ui/`.
- **Global UI State:** Manage the application's UI state (current view, selected namespace, PVC list, etc.) using a simple global state object to minimize complexity.
- **Navigation Controller:** Implement a dedicated navigation controller or router to handle transitions between different views (e.g., Main Menu -> Namespace Selection -> PVC Selection).
- **View Migration:** Migrate all existing views to Mosaic/Jetpack Compose components:
    - `MainMenuView`
    - `NamespaceSelectionView`
    - `PVCSelectionView`
    - `RestoreSnapshotView`
    - `SnapshotBackupView`
- **Legacy Removal:** Once the migration is complete and verified, remove the Lanterna (3.1.1) dependency and its related code from the `modules/client` module.

## Non-Functional Requirements
- **Performance:** Ensure UI updates are efficient and don't introduce noticeable lag compared to the Lanterna implementation.
- **Maintainability:** Leverage Compose's declarative nature to simplify the UI code and improve readability.
- **Error Handling:** Gracefully handle terminal size changes or other common TUI-related errors.

## Acceptance Criteria
1. All current functionality (browsing namespaces, PVCs, snapshots, backups, and performing restores) is available in the new Jetpack Compose-based TUI.
2. Navigation between screens works correctly via the new Navigation Controller.
3. UI state is consistently managed and updated across different views.
4. The `modules/client` module builds successfully without any Lanterna dependencies.
5. All new UI code has at least 70% unit test coverage.

## Out of Scope
- Major architectural changes to `modules/server` or `modules/common`.
- Adding completely new features not present in the current Lanterna TUI.
- Supporting legacy terminals that cannot handle Mosaic's requirements.
