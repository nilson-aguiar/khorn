# Implementation Plan: Application Start Options

## Phase 1: Terminal Detection and Fallback Preparation
- [ ] Task: Implement terminal detection logic
    - [ ] Create `TerminalDetector` in `modules/client` to check for active TTY.
    - [ ] Write unit tests for `TerminalDetector`.
- [ ] Task: Integrate basic Compose Window dependency
    - [ ] Update `modules/client/build.gradle.kts` to include Compose Desktop dependencies.
    - [ ] Verify Gradle sync succeeds.
- [ ] Task: Create minimal Compose Fallback window
    - [ ] Implement `FallbackWindow.kt` in `modules/client/src/main/kotlin/io/nilsonaguiar/khorn/ui/`.
    - [ ] Add basic UI elements to indicate fallback mode.
    - [ ] Write basic UI tests for the fallback window.
- [ ] Task: Update Main entry point
    - [ ] Modify `Main.kt` to use `TerminalDetector`.
    - [ ] Launch `FallbackWindow` if no terminal is detected, else launch the TUI.
- [ ] Task: Conductor - User Manual Verification 'Terminal Detection and Fallback Preparation' (Protocol in workflow.md)

## Phase 2: Embedded Terminal Emulator Integration
- [ ] Task: Research and add embedded terminal library
    - [ ] Evaluate available embedded terminal emulators for Compose Desktop (e.g., Jediterm).
    - [ ] Add the chosen library dependency to `modules/client`.
- [ ] Task: Implement Embedded Terminal in Compose
    - [ ] Modify `FallbackWindow.kt` to host the embedded terminal component.
    - [ ] Connect the embedded terminal to the `khorn` TUI output stream.
- [ ] Task: Conductor - User Manual Verification 'Embedded Terminal Emulator Integration' (Protocol in workflow.md)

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