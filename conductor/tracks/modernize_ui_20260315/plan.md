# Implementation Plan: Modernize UI with Moderna and Jetpack Compose

## Phase 1: Research and Setup
- [~] Task: Update Tech Stack and Setup Environment
    - [ ] Update `conductor/tech-stack.md` with Moderna and Jetpack Compose.
    - [ ] Add necessary dependencies for Moderna and Jetpack Compose to `pom.xml`.
    - [ ] Create a basic "Hello World" with the new UI stack to verify setup.
- [ ] Task: Conductor - User Manual Verification 'Phase 1: Research and Setup' (Protocol in workflow.md)

## Phase 2: Core Components Implementation
- [ ] Task: Main View and Navigation Setup
    - [ ] Implement the main layout structure using Moderna.
    - [ ] Implement the main menu view.
    - [ ] Set up basic navigation between placeholder views.
- [ ] Task: Selection Views Migration
    - [ ] Implement the Namespace selection view with Jetpack Compose.
    - [ ] Implement the PVC selection view with Jetpack Compose.
- [ ] Task: Conductor - User Manual Verification 'Phase 2: Core Components Implementation' (Protocol in workflow.md)

## Phase 3: Resource Views and Functionality
- [ ] Task: Snapshots and Backups Migration
    - [ ] Implement the Snapshot list view with Jetpack Compose.
    - [ ] Implement the Backup list view with Jetpack Compose.
- [ ] Task: Functional Integration
    - [ ] Connect `LonghornService` to the new UI components.
    - [ ] Implement the restore workflow with confirmation dialogs.
- [ ] Task: Conductor - User Manual Verification 'Phase 3: Resource Views and Functionality' (Protocol in workflow.md)

## Phase 4: Verification and Cleanup
- [ ] Task: UI Polish and Testing
    - [ ] Apply color-coded status and modern box-drawing characters (as per guidelines).
    - [ ] Perform integration testing across all views.
- [ ] Task: Lanterna Removal
    - [ ] Identify and remove all Lanterna-related code and dependencies.
    - [ ] Final verification of the standalone JAR build.
- [ ] Task: Conductor - User Manual Verification 'Phase 4: Verification and Cleanup' (Protocol in workflow.md)
