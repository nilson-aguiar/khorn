# Implementation Plan: TUI Migration to Jetpack Compose (Mosaic)

## Phase 1: Infrastructure & Foundation [checkpoint: aab4cd2]
Set up the core navigation and state management systems for the new TUI.

- [x] Task: Initialize Mosaic dependency in `modules/client/build.gradle.kts`
- [x] Task: Implement `NavigationController` and `Screen` sealed class for view management
- [x] Task: Define `GlobalUIState` object to manage shared application state
- [x] Task: Create a base `ComposeView` interface or abstract class for Mosaic screens
- [x] Task: Conductor - User Manual Verification 'Phase 1: Infrastructure & Foundation' (Protocol in workflow.md)

## Phase 2: View Migration (Incremental) [checkpoint: 39cf6ca]
Migrate each existing view one by one, ensuring functionality is preserved.

- [x] Task: Migrate `MainMenuView` to Jetpack Compose/Mosaic
- [x] Task: Migrate `NamespaceSelectionView` to Jetpack Compose/Mosaic
- [x] Task: Migrate `PVCSelectionView` to Jetpack Compose/Mosaic
- [x] Task: Migrate `SnapshotBackupView` to Jetpack Compose/Mosaic
- [x] Task: Migrate `RestoreSnapshotView` to Jetpack Compose/Mosaic
- [x] Task: Conductor - User Manual Verification 'Phase 2: View Migration (Incremental)' (Protocol in workflow.md)

## Phase 3: Integration & Entry Point
Connect the new UI components to the application's entry point and remove legacy code.

- [ ] Task: Update `LonghornTUI.kt` and `Main.kt` to launch the Mosaic app
- [ ] Task: Verify end-to-end functionality of all screens and transitions
- [ ] Task: Remove Lanterna (3.1.1) dependency and all legacy UI code
- [ ] Task: Perform a final build and test run of the entire application
- [ ] Task: Conductor - User Manual Verification 'Phase 3: Integration & Entry Point' (Protocol in workflow.md)
