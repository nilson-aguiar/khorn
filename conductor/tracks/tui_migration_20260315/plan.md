# Implementation Plan: TUI Migration to Jetpack Compose (Mosaic)

## Phase 1: Infrastructure & Foundation
Set up the core navigation and state management systems for the new TUI.

- [ ] Task: Initialize Mosaic dependency in `modules/client/build.gradle.kts`
- [ ] Task: Implement `NavigationController` and `Screen` sealed class for view management
- [ ] Task: Define `GlobalUIState` object to manage shared application state
- [ ] Task: Create a base `ComposeView` interface or abstract class for Mosaic screens
- [ ] Task: Conductor - User Manual Verification 'Phase 1: Infrastructure & Foundation' (Protocol in workflow.md)

## Phase 2: View Migration (Incremental)
Migrate each existing view one by one, ensuring functionality is preserved.

- [ ] Task: Migrate `MainMenuView` to Jetpack Compose/Mosaic
- [ ] Task: Migrate `NamespaceSelectionView` to Jetpack Compose/Mosaic
- [ ] Task: Migrate `PVCSelectionView` to Jetpack Compose/Mosaic
- [ ] Task: Migrate `SnapshotBackupView` to Jetpack Compose/Mosaic
- [ ] Task: Migrate `RestoreSnapshotView` to Jetpack Compose/Mosaic
- [ ] Task: Conductor - User Manual Verification 'Phase 2: View Migration (Incremental)' (Protocol in workflow.md)

## Phase 3: Integration & Entry Point
Connect the new UI components to the application's entry point and remove legacy code.

- [ ] Task: Update `LonghornTUI.kt` and `Main.kt` to launch the Mosaic app
- [ ] Task: Verify end-to-end functionality of all screens and transitions
- [ ] Task: Remove Lanterna (3.1.1) dependency and all legacy UI code
- [ ] Task: Perform a final build and test run of the entire application
- [ ] Task: Conductor - User Manual Verification 'Phase 3: Integration & Entry Point' (Protocol in workflow.md)
