# Implementation Plan: Application Start Options

## Phase 1: Terminal Detection and Fallback Preparation [checkpoint: 6c483a7]
- [x] Task: Implement terminal detection logic
    - [x] Create `TerminalDetector` in `modules/client` to check for active TTY.
    - [x] Write unit tests for `TerminalDetector`.
- [x] Task: Integrate basic Compose Window dependency
    - [x] Update `modules/client/build.gradle.kts` to include Compose Desktop dependencies.
    - [x] Verify Gradle sync succeeds.
- [x] Task: Create minimal Compose Fallback window
    - [x] Implement `FallbackWindow.kt` in `modules/client/src/main/kotlin/io/nilsonaguiar/khorn/ui/`.
    - [x] Add basic UI elements to indicate fallback mode.
    - [x] Write basic UI tests for the fallback window.
- [x] Task: Update Main entry point
    - [x] Modify `Main.kt` to use `TerminalDetector`.
    - [x] Launch `FallbackWindow` if no terminal is detected, else launch the TUI.
- [x] Task: Conductor - User Manual Verification 'Terminal Detection and Fallback Preparation' (Protocol in workflow.md)

## Phase 2: Refactor to Fail-Fast on No TTY [checkpoint: 57e1415]
- [x] Task: Remove GUI Fallback components
    - [x] Delete `FallbackWindow.kt` and `FallbackWindowTest.kt`.
    - [x] Remove Compose Desktop and BossTerm dependencies from `modules/client/build.gradle.kts`.
- [x] Task: Implement Fail-Fast in Main
    - [x] Modify `Main.kt` to exit with an error message and code `1` if `!isInteractive`.
- [x] Task: Conductor - User Manual Verification 'Refactor to Fail-Fast on No TTY' (Protocol in workflow.md)

## Phase 3: Native Binary Build Configuration (GraalVM)
- [ ] Task: Configure GraalVM Native Image plugin
    - [ ] Add the GraalVM Native Image Gradle plugin to the project build configuration.
    - [ ] Configure native-image options in `modules/client/build.gradle.kts` for target platforms.
- [ ] Task: Address reflection and native image compatibility
    - [ ] Identify reflection usages (e.g., Jackson, Fabric8) and configure `reflect-config.json` or use GraalVM reachability metadata.
    - [ ] Test building the native executable locally.
- [ ] Task: Fix native image build issues
    - [ ] Resolve any runtime errors in the native executable.
- [ ] Task: Conductor - User Manual Verification 'Native Binary Build Configuration' (Protocol in workflow.md)